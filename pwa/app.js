import {
  APP_STRINGS,
  APP_VERSION,
  CATEGORIES,
  DATA_SCHEMA_VERSION,
  DIETARY_SECTIONS,
  INDIAN_STATES,
  LANGUAGES,
  NON_VEG_CATEGORY_IDS,
  RECIPES,
  VEG_CATEGORY_IDS
} from "./recipes-data.js";

export const STORAGE_KEYS = {
  language: "indian_recipes_lang",
  favorites: "indian_recipes_favs",
  reviews: "indian_recipes_reviews",
  views: "indian_recipes_views",
  checkedIngredients: "indian_recipes_checked_ingredients",
  completedSteps: "indian_recipes_completed_steps",
  schemaVersion: "indian_recipes_schema_version"
};

export function migrateAndSanitizeUserStorage(storage) {
  if (!storage || typeof storage.getItem !== "function" || typeof storage.setItem !== "function") {
    return;
  }

  const safeParse = (key) => {
    try {
      const raw = storage.getItem(key);
      return raw ? JSON.parse(raw) : null;
    } catch {
      return null;
    }
  };

  // Preserve all user favourites cleanly without wiping any valid entries
  const rawFavs = safeParse(STORAGE_KEYS.favorites);
  if (Array.isArray(rawFavs)) {
    const cleanedFavs = Array.from(
      new Set(rawFavs.filter((id) => typeof id === "string" && id.trim().length > 0))
    );
    if (cleanedFavs.length !== rawFavs.length) {
      storage.setItem(STORAGE_KEYS.favorites, JSON.stringify(cleanedFavs));
    }
  }

  // Preserve all locally saved ratings & reviews cleanly
  const rawReviews = safeParse(STORAGE_KEYS.reviews);
  if (rawReviews && typeof rawReviews === "object" && !Array.isArray(rawReviews)) {
    let changed = false;
    const cleanedReviews = {};
    for (const [recipeId, list] of Object.entries(rawReviews)) {
      if (!Array.isArray(list)) {
        changed = true;
        continue;
      }
      const validList = list
        .filter((rev) => rev && typeof rev === "object")
        .map((rev) => {
          const ratingNum = Number(rev.rating);
          const clampedRating = Number.isFinite(ratingNum)
            ? Math.min(5, Math.max(1, Math.round(ratingNum)))
            : 5;
          if (clampedRating !== rev.rating) changed = true;
          return {
            ...rev,
            recipeId: rev.recipeId || recipeId,
            rating: clampedRating,
            authorName: typeof rev.authorName === "string" && rev.authorName.trim() ? rev.authorName : "Home Cook",
            comment: typeof rev.comment === "string" ? rev.comment : ""
          };
        });
      cleanedReviews[recipeId] = validList;
    }
    if (changed) {
      storage.setItem(STORAGE_KEYS.reviews, JSON.stringify(cleanedReviews));
    }
  }

  // Preserve view counts cleanly
  const rawViews = safeParse(STORAGE_KEYS.views);
  if (rawViews && typeof rawViews === "object" && !Array.isArray(rawViews)) {
    let changed = false;
    const cleanedViews = {};
    for (const [recipeId, count] of Object.entries(rawViews)) {
      const n = Number(count);
      if (Number.isFinite(n) && n >= 0) {
        cleanedViews[recipeId] = Math.floor(n);
      } else {
        changed = true;
      }
    }
    if (changed) {
      storage.setItem(STORAGE_KEYS.views, JSON.stringify(cleanedViews));
    }
  }

  try {
    storage.setItem(STORAGE_KEYS.schemaVersion, String(DATA_SCHEMA_VERSION));
  } catch {
    // Ignore storage quota errors safely
  }
}

const STATE_BY_ID = Object.fromEntries(INDIAN_STATES.map((s) => [s.id, s]));
const CATEGORY_BY_ID = Object.fromEntries(CATEGORIES.map((c) => [c.id, c]));
const RECIPE_BY_ID = Object.fromEntries(RECIPES.map((r) => [r.id, r]));

// Pure State & Domain Helpers (reused by UI and unit tests)
export function getCategoriesForSection(sectionId) {
  if (sectionId === "veg") {
    return VEG_CATEGORY_IDS.map((id) => CATEGORY_BY_ID[id]).filter(Boolean);
  }
  if (sectionId === "non_veg") {
    return NON_VEG_CATEGORY_IDS.map((id) => CATEGORY_BY_ID[id]).filter(Boolean);
  }
  return CATEGORIES;
}

export function getSectionRecipes(sectionId, recipes = RECIPES) {
  if (sectionId === "veg") return recipes.filter((r) => r.isVegetarian);
  if (sectionId === "non_veg") return recipes.filter((r) => !r.isVegetarian);
  return recipes;
}

export function matchesRecipeQuery(recipe, query) {
  const trimmed = (query || "").trim().toLowerCase();
  if (!trimmed) return true;
  const en = (recipe.title.en || "").toLowerCase();
  const hi = (recipe.title.hi || "").toLowerCase();
  return en.includes(trimmed) || hi.includes(trimmed);
}

export function filterHomeRecipes({
  sectionId = "all",
  categoryId = null,
  searchQuery = "",
  recipes = RECIPES
}) {
  return getSectionRecipes(sectionId, recipes).filter((recipe) => {
    const matchesCat = !categoryId || recipe.categoryId === categoryId;
    const matchesSearch = matchesRecipeQuery(recipe, searchQuery);
    return matchesCat && matchesSearch;
  });
}

export function filterStateRecipes({
  sectionId = "all",
  stateId = null,
  recipes = RECIPES
}) {
  return getSectionRecipes(sectionId, recipes).filter((recipe) => {
    return !stateId || recipe.stateId === stateId;
  });
}

export function getAverageRating(reviewsByRecipeId, recipeId) {
  const reviews = reviewsByRecipeId[recipeId] || [];
  if (reviews.length === 0) return null;
  const total = reviews.reduce((sum, r) => sum + Number(r.rating || 0), 0);
  return total / reviews.length;
}

export function getReviewCount(reviewsByRecipeId, recipeId) {
  return (reviewsByRecipeId[recipeId] || []).length;
}

export function getViewCount(viewCountsByRecipeId, recipeId) {
  return viewCountsByRecipeId[recipeId] || 0;
}

export function getActivityScore(recipe, { favoriteIds, reviewsByRecipeId, viewCountsByRecipeId }) {
  const views = getViewCount(viewCountsByRecipeId, recipe.id);
  const favBonus = favoriteIds.includes(recipe.id) ? 3 : 0;
  const revCount = getReviewCount(reviewsByRecipeId, recipe.id);
  const avg = getAverageRating(reviewsByRecipeId, recipe.id) || 0;
  const ratingBonus = avg >= 4.0 ? 2 : 0;
  return views + favBonus + revCount * 2 + ratingBonus;
}

export function getTopRatedRecipes({
  sectionId = "all",
  reviewsByRecipeId = {},
  viewCountsByRecipeId = {},
  recipes = RECIPES
}) {
  return getSectionRecipes(sectionId, recipes)
    .filter((r) => getReviewCount(reviewsByRecipeId, r.id) > 0)
    .sort((a, b) => {
      const avgDiff = (getAverageRating(reviewsByRecipeId, b.id) || 0) - (getAverageRating(reviewsByRecipeId, a.id) || 0);
      if (avgDiff !== 0) return avgDiff;
      const revDiff = getReviewCount(reviewsByRecipeId, b.id) - getReviewCount(reviewsByRecipeId, a.id);
      if (revDiff !== 0) return revDiff;
      return getViewCount(viewCountsByRecipeId, b.id) - getViewCount(viewCountsByRecipeId, a.id);
    })
    .slice(0, 8);
}

export function getTrendingRecipes({
  sectionId = "all",
  favoriteIds = [],
  reviewsByRecipeId = {},
  viewCountsByRecipeId = {},
  recipes = RECIPES
}) {
  const ctx = { favoriteIds, reviewsByRecipeId, viewCountsByRecipeId };
  return getSectionRecipes(sectionId, recipes)
    .filter((r) => getActivityScore(r, ctx) > 0)
    .sort((a, b) => {
      const scoreDiff = getActivityScore(b, ctx) - getActivityScore(a, ctx);
      if (scoreDiff !== 0) return scoreDiff;
      const viewDiff = getViewCount(viewCountsByRecipeId, b.id) - getViewCount(viewCountsByRecipeId, a.id);
      if (viewDiff !== 0) return viewDiff;
      return (getAverageRating(reviewsByRecipeId, b.id) || 0) - (getAverageRating(reviewsByRecipeId, a.id) || 0);
    })
    .slice(0, 8);
}

export function escapeHtml(str) {
  return String(str ?? "")
    .replaceAll("&", "&amp;")
    .replaceAll("<", "&lt;")
    .replaceAll(">", "&gt;")
    .replaceAll('"', "&quot;")
    .replaceAll("'", "&#39;");
}

// Inline crisp SVG icons
function svgIcon(name, size = 20) {
  const common = `width="${size}" height="${size}" viewBox="0 0 24 24" fill="currentColor" aria-hidden="true"`;
  switch (name) {
    case "home":
      return `<svg ${common}><path d="M10 20v-6h4v6h5v-8h3L12 3 2 12h3v8z"/></svg>`;
    case "home_outline":
      return `<svg ${common}><path d="M12 5.69l5 4.5V18h-2v-6H9v6H7v-7.81l5-4.5M12 3L2 12h3v8h6v-6h2v6h6v-8h3L12 3z"/></svg>`;
    case "location":
      return `<svg ${common}><path d="M12 2C8.13 2 5 5.13 5 9c0 5.25 7 13 7 13s7-7.75 7-13c0-3.87-3.13-7-7-7zm0 9.5A2.5 2.5 0 1 1 12 6.5a2.5 2.5 0 0 1 0 5z"/></svg>`;
    case "location_outline":
      return `<svg ${common}><path d="M12 2C8.13 2 5 5.13 5 9c0 5.25 7 13 7 13s7-7.75 7-13c0-3.87-3.13-7-7-7zm0 16.55C9.83 15.86 7 11.96 7 9a5 5 0 0 1 10 0c0 2.96-2.83 6.86-5 9.55zM12 6.5a2.5 2.5 0 1 0 0 5 2.5 2.5 0 0 0 0-5z"/></svg>`;
    case "fav":
      return `<svg ${common}><path d="M12 21.35l-1.45-1.32C5.4 15.36 2 12.28 2 8.5 2 5.42 4.42 3 7.5 3c1.74 0 3.41.81 4.5 2.09C13.09 3.81 14.76 3 16.5 3 19.58 3 22 5.42 22 8.5c0 3.78-3.4 6.86-8.55 11.54L12 21.35z"/></svg>`;
    case "fav_outline":
      return `<svg ${common}><path d="M16.5 3c-1.74 0-3.41.81-4.5 2.09C10.91 3.81 9.24 3 7.5 3 4.42 3 2 5.42 2 8.5c0 3.78 3.4 6.86 8.55 11.54L12 21.35l1.45-1.32C18.6 15.36 22 12.28 22 8.5 22 5.42 19.58 3 16.5 3zm-4.4 15.55-.1.1-.1-.1C7.14 14.24 4 11.39 4 8.5 4 6.5 5.5 5 7.5 5c1.54 0 3.04.99 3.57 2.36h1.87C13.46 5.99 14.96 5 16.5 5 18.5 5 20 6.5 20 8.5c0 2.89-3.14 5.74-7.9 10.05z"/></svg>`;
    case "info":
      return `<svg ${common}><path d="M12 2C6.48 2 2 6.48 2 12s4.48 10 10 10 10-4.48 10-10S17.52 2 12 2zm1 15h-2v-6h2v6zm0-8h-2V7h2v2z"/></svg>`;
    case "info_outline":
      return `<svg ${common}><path d="M11 7h2v2h-2zm0 4h2v6h-2zm1-9C6.48 2 2 6.48 2 12s4.48 10 10 10 10-4.48 10-10S17.52 2 12 2zm0 18c-4.41 0-8-3.59-8-8s3.59-8 8-8 8 3.59 8 8-3.59 8-8 8z"/></svg>`;
    case "translate":
      return `<svg ${common}><path d="M12.87 15.07l-2.54-2.51.03-.03A17.52 17.52 0 0 0 14.07 6H17V4h-7V2H8v2H1v2h11.17C11.5 7.92 10.44 9.75 9 11.35 8.07 10.32 7.3 9.19 6.69 8h-2c.73 1.63 1.73 3.17 2.98 4.56l-5.09 5.02L4 19l5-5 3.11 3.11.76-2.04zM18.5 10h-2L12 22h2l1.12-3h4.75L21 22h2l-4.5-12zm-2.62 7l1.62-4.33L19.12 17h-3.24z"/></svg>`;
    case "search":
      return `<svg ${common}><path d="M15.5 14h-.79l-.28-.27A6.471 6.471 0 0 0 16 9.5 6.5 6.5 0 1 0 9.5 16c1.61 0 3.09-.59 4.23-1.57l.27.28v.79l5 4.99L20.49 19l-4.99-5zm-6 0C7.01 14 5 11.99 5 9.5S7.01 5 9.5 5 14 7.01 14 9.5 11.99 14 9.5 14z"/></svg>`;
    case "clear":
      return `<svg ${common}><path d="M19 6.41L17.59 5 12 10.59 6.41 5 5 6.41 10.59 12 5 17.59 6.41 19 12 13.41 17.59 19 19 17.59 13.41 12z"/></svg>`;
    case "star":
      return `<svg ${common}><path d="M12 17.27L18.18 21l-1.64-7.03L22 9.24l-7.19-.61L12 2 9.19 8.63 2 9.24l5.46 4.73L5.82 21z"/></svg>`;
    case "star_outline":
      return `<svg ${common}><path d="M22 9.24l-7.19-.62L12 2 9.19 8.63 2 9.24l5.46 4.73L5.82 21 12 17.27 18.18 21l-1.63-7.03L22 9.24zM12 15.4l-3.76 2.27 1-4.28-3.32-2.88 4.38-.38L12 6.1l1.71 4.04 4.38.38-3.32 2.88 1 4.28L12 15.4z"/></svg>`;
    case "flame":
      return `<svg ${common}><path d="M13.5.67s.74 2.65.74 4.8c0 2.06-1.35 3.73-3.41 3.73-2.07 0-3.63-1.67-3.63-3.73l.03-.36C5.21 7.51 4 10.62 4 14c0 4.42 3.58 8 8 8s8-3.58 8-8C20 8.61 17.41 3.8 13.5.67zM11.71 19c-1.78 0-3.22-1.4-3.22-3.14 0-1.62 1.05-2.76 2.81-3.12 1.77-.36 3.6-1.21 4.62-2.58.39 1.29.59 2.65.59 4.04 0 2.65-2.15 4.8-4.8 4.8z"/></svg>`;
    case "eye":
      return `<svg ${common}><path d="M12 4.5C7 4.5 2.73 7.61 1 12c1.73 4.39 6 7.5 11 7.5s9.27-3.11 11-7.5c-1.73-4.39-6-7.5-11-7.5zM12 17c-2.76 0-5-2.24-5-5s2.24-5 5-5 5 2.24 5 5-2.24 5-5 5zm0-8c-1.66 0-3 1.34-3 3s1.34 3 3 3 3-1.34 3-3-1.34-3-3-3z"/></svg>`;
    case "clock":
      return `<svg ${common}><path d="M11.99 2C6.47 2 2 6.48 2 12s4.47 10 9.99 10C17.52 22 22 17.52 22 12S17.52 2 11.99 2zM12 20c-4.42 0-8-3.58-8-8s3.58-8 8-8 8 3.58 8 8-3.58 8-8 8zm.5-13H11v6l5.25 3.15.75-1.23-4.5-2.67z"/></svg>`;
    case "explore":
      return `<svg ${common}><path d="M12 10.9c-.61 0-1.1.49-1.1 1.1s.49 1.1 1.1 1.1c.61 0 1.1-.49 1.1-1.1s-.49-1.1-1.1-1.1zM12 2C6.48 2 2 6.48 2 12s4.48 10 10 10 10-4.48 10-10S17.52 2 12 2zm2.19 12.19L6 18l3.81-8.19L18 6l-3.81 8.19z"/></svg>`;
    case "public":
      return `<svg ${common}><path d="M12 2C6.48 2 2 6.48 2 12s4.48 10 10 10 10-4.48 10-10S17.52 2 12 2zm-1 17.93c-3.95-.49-7-3.85-7-7.93 0-.62.08-1.21.21-1.79L9 15v1c0 1.1.9 2 2 2v1.93zm6.9-2.54c-.26-.81-1-1.39-1.9-1.39h-1v-3c0-.55-.45-1-1-1H8v-2h2c.55 0 1-.45 1-1V7h2c1.1 0 2-.9 2-2v-.41c2.93 1.19 5 4.06 5 7.41 0 2.08-.8 3.97-2.1 5.39z"/></svg>`;
    case "restaurant":
      return `<svg ${common}><path d="M11 9H9V2H7v7H5V2H3v7c0 2.12 1.66 3.84 3.75 3.97V22h2.5v-9.03C11.34 12.84 13 11.12 13 9V2h-2v7zm5-3v8h2.5v8H21V2c-2.76 0-5 2.24-5 4z"/></svg>`;
    case "arrow_back":
      return `<svg ${common}><path d="M20 11H7.83l5.59-5.59L12 4l-8 8 8 8 1.41-1.41L7.83 13H20v-2z"/></svg>`;
    case "group":
      return `<svg ${common}><path d="M16 11c1.66 0 2.99-1.34 2.99-3S17.66 5 16 5c-1.66 0-3 1.34-3 3s1.34 3 3 3zm-8 0c1.66 0 2.99-1.34 2.99-3S9.66 5 8 5C6.34 5 5 6.34 5 8s1.34 3 3 3zm0 2c-2.33 0-7 1.17-7 3.5V19h14v-2.5c0-2.33-4.67-3.5-7-3.5zm8 0c-.29 0-.62.02-.97.05 1.16.84 1.97 1.97 1.97 3.45V19h6v-2.5c0-2.33-4.67-3.5-7-3.5z"/></svg>`;
    case "check":
      return `<svg ${common}><path d="M9 16.17L4.83 12l-1.42 1.41L9 19 21 7l-1.41-1.41z"/></svg>`;
    case "check_circle":
      return `<svg ${common}><path d="M12 2C6.48 2 2 6.48 2 12s4.48 10 10 10 10-4.48 10-10S17.52 2 12 2zm-2 15l-5-5 1.41-1.41L10 14.17l7.59-7.59L19 8l-9 9z"/></svg>`;
    case "radio_unchecked":
      return `<svg ${common}><path d="M12 2C6.48 2 2 6.48 2 12s4.48 10 10 10 10-4.48 10-10S17.52 2 12 2zm0 18c-4.42 0-8-3.58-8-8s3.58-8 8-8 8 3.58 8 8-3.58 8-8 8z"/></svg>`;
    case "person":
      return `<svg ${common}><path d="M12 12c2.21 0 4-1.79 4-4s-1.79-4-4-4-4 1.79-4 4 1.79 4 4 4zm0 2c-2.67 0-8 1.34-8 4v2h16v-2c0-2.66-5.33-4-8-4z"/></svg>`;
    case "cloud_off":
      return `<svg ${common}><path d="M19.35 10.04A7.49 7.49 0 0 0 12 4c-1.48 0-2.85.43-4.01 1.17l1.46 1.46A5.48 5.48 0 0 1 12 6c3.04 0 5.5 2.46 5.5 5.5v.5H19c1.66 0 3 1.34 3 3 0 1.13-.64 2.11-1.56 2.62l1.45 1.45C23.16 18.16 24 16.68 24 15c0-2.64-2.05-4.78-4.65-4.96zM3 5.27l2.75 2.74C2.56 8.15 0 10.77 0 14c0 3.31 2.69 6 6 6h11.73l2 2L21 20.73 4.27 4 3 5.27zM7.73 10l8 8H6c-2.21 0-4-1.79-4-4s1.79-4 4-4h1.73z"/></svg>`;
    case "sparkle":
      return `<svg ${common}><path d="M19 9l1.25-2.75L23 5l-2.75-1.25L19 1l-1.25 2.75L15 5l2.75 1.25L19 9zm-7.5.5L9 4 6.5 9.5 1 12l5.5 2.5L9 20l2.5-5.5L17 12l-5.5-2.5z"/></svg>`;
    case "review":
      return `<svg ${common}><path d="M20 2H4c-1.1 0-2 .9-2 2v18l4-4h14c1.1 0 2-.9 2-2V4c0-1.1-.9-2-2-2zm-6 12H6v-2h8v2zm4-3H6V9h12v2zm0-3H6V6h12v2z"/></svg>`;
    case "install":
      return `<svg ${common}><path d="M17 1.01L7 1c-1.1 0-2 .9-2 2v18c0 1.1.9 2 2 2h10c1.1 0 2-.9 2-2V3c0-1.1-.9-1.99-2-1.99zM17 19H7V5h10v14zm-1-6h-3V8h-2v5H8l4 4 4-4z"/></svg>`;
    case "refresh":
      return `<svg ${common}><path d="M17.65 6.35A7.958 7.958 0 0 0 12 4c-4.42 0-7.99 3.58-7.99 8s3.57 8 7.99 8c3.73 0 6.84-2.55 7.73-6h-2.08A5.99 5.99 0 0 1 12 18c-3.31 0-6-2.69-6-6s2.69-6 6-6c1.66 0 3.14.69 4.22 1.78L13 11h7V4l-2.35 2.35z"/></svg>`;
    default:
      return `<svg ${common}><circle cx="12" cy="12" r="6"/></svg>`;
  }
}

function dietMarkHtml(isVeg, onSolid = false) {
  const cls = `${isVeg ? "veg" : "nonveg"} ${onSolid ? "on-solid" : ""}`;
  return `<span class="diet-mark ${cls}" aria-hidden="true">${
    isVeg ? '<span class="diet-mark-dot"></span>' : '<span class="diet-mark-triangle"></span>'
  }</span>`;
}

// Browser Runtime Controller (skipped automatically when imported in Node unit tests)
if (typeof document !== "undefined" && typeof window !== "undefined") {
  function readJson(key, fallback) {
    try {
      const raw = localStorage.getItem(key);
      return raw ? JSON.parse(raw) : fallback;
    } catch {
      return fallback;
    }
  }

  function writeJson(key, value) {
    try {
      localStorage.setItem(key, JSON.stringify(value));
    } catch {
      // Ignore storage quota issues safely
    }
  }

  // Safely migrate/normalize stored user data before reading into runtime state
  migrateAndSanitizeUserStorage(window.localStorage);

  const state = {
    language: localStorage.getItem(STORAGE_KEYS.language) === "hi" ? "hi" : "en",
    tab: "home",
    detailRecipeId: null,
    lastTabBeforeDetail: "home",
    searchQuery: "",
    selectedSection: "all",
    selectedCategory: null,
    selectedState: null,
    favoriteIds: readJson(STORAGE_KEYS.favorites, []),
    reviewsByRecipeId: readJson(STORAGE_KEYS.reviews, {}),
    viewCountsByRecipeId: readJson(STORAGE_KEYS.views, {}),
    checkedIngredientsByRecipe: readJson(STORAGE_KEYS.checkedIngredients, {}),
    completedStepsByRecipe: readJson(STORAGE_KEYS.completedSteps, {}),
    draftStars: 0,
    draftName: "",
    draftComment: "",
    showRatingError: false,
    deferredInstallPrompt: null,
    installDismissed: false,
    swRegistration: null,
    waitingWorker: null,
    updateStatus: "idle",
    updateBannerDismissed: false,
    pendingReloadAfterUpdate: false,
    isStandalone:
      window.matchMedia("(display-mode: standalone)").matches ||
      window.navigator.standalone === true,
    isOnline: navigator.onLine
  };

  function strings() {
    return APP_STRINGS[state.language] || APP_STRINGS.en;
  }

  function t(localizedObj) {
    if (!localizedObj) return "";
    return localizedObj[state.language] || localizedObj.en || "";
  }

  function parseHash() {
    const hash = (window.location.hash || "#home").replace(/^#/, "");
    if (hash.startsWith("recipe/")) {
      const recipeId = decodeURIComponent(hash.slice("recipe/".length));
      if (RECIPE_BY_ID[recipeId]) {
        if (state.detailRecipeId !== recipeId) {
          state.detailRecipeId = recipeId;
          state.draftStars = 0;
          state.draftName = "";
          state.draftComment = "";
          state.showRatingError = false;
          recordRecipeView(recipeId);
        }
        return;
      }
    }
    state.detailRecipeId = null;
    if (["home", "states", "favourites", "about"].includes(hash)) {
      state.tab = hash;
      state.lastTabBeforeDetail = hash;
    } else {
      state.tab = "home";
    }
  }

  function navigateToTab(tab) {
    state.tab = tab;
    state.lastTabBeforeDetail = tab;
    state.detailRecipeId = null;
    if (window.location.hash !== `#${tab}`) {
      window.location.hash = `#${tab}`;
    }
    renderApp();
    window.scrollTo({ top: 0, behavior: "instant" });
  }

  function openRecipe(recipeId) {
    if (!RECIPE_BY_ID[recipeId]) return;
    state.lastTabBeforeDetail = state.tab;
    state.detailRecipeId = recipeId;
    state.draftStars = 0;
    state.draftName = "";
    state.draftComment = "";
    state.showRatingError = false;
    recordRecipeView(recipeId);
    const targetHash = `#recipe/${encodeURIComponent(recipeId)}`;
    if (window.location.hash !== targetHash) {
      window.location.hash = targetHash;
    }
    renderApp();
    window.scrollTo({ top: 0, behavior: "instant" });
  }

  function goBackFromDetail() {
    state.detailRecipeId = null;
    const targetHash = `#${state.lastTabBeforeDetail || "home"}`;
    if (window.history.length > 1) {
      window.history.back();
    } else {
      window.location.hash = targetHash;
    }
  }

  function setLanguage(langCode) {
    state.language = langCode === "hi" ? "hi" : "en";
    localStorage.setItem(STORAGE_KEYS.language, state.language);
    document.documentElement.lang = state.language;
    document.documentElement.setAttribute("data-lang", state.language);
    renderApp();
  }

  function toggleFavorite(recipeId) {
    const idx = state.favoriteIds.indexOf(recipeId);
    if (idx >= 0) {
      state.favoriteIds = state.favoriteIds.filter((id) => id !== recipeId);
    } else {
      state.favoriteIds = [...state.favoriteIds, recipeId];
    }
    writeJson(STORAGE_KEYS.favorites, state.favoriteIds);
    renderApp();
  }

  function selectSection(sectionId) {
    state.selectedSection = sectionId;
    const validCats = getCategoriesForSection(sectionId).map((c) => c.id);
    if (state.selectedCategory && !validCats.includes(state.selectedCategory)) {
      state.selectedCategory = null;
    }
    renderApp();
  }

  function selectCategory(categoryId) {
    state.selectedCategory = state.selectedCategory === categoryId ? null : categoryId;
    renderApp();
  }

  function selectState(stateId) {
    state.selectedState = state.selectedState === stateId ? null : stateId;
    renderApp();
  }

  function recordRecipeView(recipeId) {
    state.viewCountsByRecipeId = {
      ...state.viewCountsByRecipeId,
      [recipeId]: (state.viewCountsByRecipeId[recipeId] || 0) + 1
    };
    writeJson(STORAGE_KEYS.views, state.viewCountsByRecipeId);
  }

  function toggleIngredient(recipeId, index) {
    const current = state.checkedIngredientsByRecipe[recipeId] || [];
    const updated = current.includes(index)
      ? current.filter((i) => i !== index)
      : [...current, index];
    state.checkedIngredientsByRecipe = {
      ...state.checkedIngredientsByRecipe,
      [recipeId]: updated
    };
    writeJson(STORAGE_KEYS.checkedIngredients, state.checkedIngredientsByRecipe);
    renderApp();
  }

  function toggleStep(recipeId, index) {
    const current = state.completedStepsByRecipe[recipeId] || [];
    const updated = current.includes(index)
      ? current.filter((i) => i !== index)
      : [...current, index];
    state.completedStepsByRecipe = {
      ...state.completedStepsByRecipe,
      [recipeId]: updated
    };
    writeJson(STORAGE_KEYS.completedSteps, state.completedStepsByRecipe);
    renderApp();
  }

  function submitReview(recipeId) {
    if (state.draftStars < 1 || state.draftStars > 5) {
      state.showRatingError = true;
      renderApp();
      return;
    }
    const now = Date.now();
    const review = {
      id: `${recipeId}_${now}`,
      recipeId,
      authorName: state.draftName.trim() || "Home Cook",
      rating: state.draftStars,
      comment: state.draftComment.trim(),
      timestampMillis: now
    };
    const existing = state.reviewsByRecipeId[recipeId] || [];
    state.reviewsByRecipeId = {
      ...state.reviewsByRecipeId,
      [recipeId]: [review, ...existing]
    };
    writeJson(STORAGE_KEYS.reviews, state.reviewsByRecipeId);
    state.draftStars = 0;
    state.draftName = "";
    state.draftComment = "";
    state.showRatingError = false;
    renderApp();
  }

  function renderLanguagePill() {
    const s = strings();
    return `
      <div class="lang-pill" role="radiogroup" aria-label="${escapeHtml(s.switchLanguageDesc)}" data-testid="language_selector_pill">
        <span class="lang-pill-icon">${svgIcon("translate", 16)}</span>
        ${LANGUAGES.map((lang) => {
          const active = lang.code === state.language;
          return `
            <button
              type="button"
              class="lang-option ${active ? "active" : ""}"
              role="radio"
              aria-checked="${active}"
              data-action="set-lang"
              data-lang="${lang.code}"
              data-testid="language_option_${lang.code}"
            >${escapeHtml(lang.shortLabel)}</button>
          `;
        }).join("")}
      </div>
    `;
  }

  function renderDietarySelector() {
    return `
      <div class="dietary-row">
        ${DIETARY_SECTIONS.map((sec) => {
          const selected = state.selectedSection === sec.id;
          let selectedClass = "";
          if (selected) {
            selectedClass =
              sec.id === "all"
                ? "selected-all"
                : sec.id === "veg"
                  ? "selected-veg"
                  : "selected-nonveg";
          }
          const leading =
            sec.id === "all"
              ? svgIcon("restaurant", 16)
              : sec.id === "veg"
                ? dietMarkHtml(true, selected)
                : dietMarkHtml(false, selected);

          return `
            <button
              type="button"
              class="dietary-chip ${selectedClass}"
              data-action="select-section"
              data-section="${sec.id}"
              data-testid="section_chip_${sec.id}"
            >
              ${leading}
              <span>${escapeHtml(t(sec.title))}</span>
            </button>
          `;
        }).join("")}
      </div>
    `;
  }

  function renderRecipeCard(recipe) {
    const s = strings();
    const title = t(recipe.title);
    const desc = t(recipe.shortDescription);
    const stateObj = STATE_BY_ID[recipe.stateId];
    const catObj = CATEGORY_BY_ID[recipe.categoryId];
    const stateName = stateObj ? t(stateObj.displayName) : "";
    const catName = catObj ? t(catObj.title) : "";
    const totalMinutes = recipe.prepTimeMinutes + recipe.cookTimeMinutes;
    const isFav = state.favoriteIds.includes(recipe.id);
    const avg = getAverageRating(state.reviewsByRecipeId, recipe.id);
    const revCount = getReviewCount(state.reviewsByRecipeId, recipe.id);

    const mediaHtml = recipe.image
      ? `<img src="${escapeHtml(recipe.image)}" alt="${escapeHtml(title)}" loading="lazy" decoding="async" /><div class="media-scrim"></div>`
      : `<div class="neutral-placeholder"><div class="neutral-placeholder-circle">${svgIcon("restaurant", 32)}</div></div>`;

    return `
      <article class="recipe-card" data-testid="recipe_card_${escapeHtml(recipe.id)}">
        <div class="recipe-media-wrap" data-action="open-recipe" data-id="${escapeHtml(recipe.id)}">
          ${mediaHtml}
          <div class="state-pill">
            <span style="color: var(--primary); display:inline-flex;">${svgIcon("location", 14)}</span>
            <span>${escapeHtml(stateName)}</span>
          </div>
          <button
            type="button"
            class="fav-circle-btn ${isFav ? "active" : ""}"
            aria-label="${escapeHtml(isFav ? s.removeFavouriteDesc : s.addFavouriteDesc)}"
            data-action="toggle-fav"
            data-id="${escapeHtml(recipe.id)}"
            data-testid="fav_button_${escapeHtml(recipe.id)}"
          >
            ${svgIcon(isFav ? "fav" : "fav_outline", 22)}
          </button>
          <div class="media-bottom-row">
            <div class="cat-badge">
              <span>${escapeHtml(catName)}</span>
            </div>
            <div class="time-badge ${recipe.image ? "" : "light-surface"}">
              ${svgIcon("clock", 14)}
              <span>${totalMinutes} ${escapeHtml(s.minutesUnit)}</span>
            </div>
          </div>
        </div>
        <div class="recipe-card-body" data-action="open-recipe" data-id="${escapeHtml(recipe.id)}">
          <div class="recipe-title-row">
            ${dietMarkHtml(recipe.isVegetarian)}
            <h3 class="recipe-title">${escapeHtml(title)}</h3>
            ${
              avg !== null && revCount > 0
                ? `<span class="rating-pill">${svgIcon("star", 13)} ${avg.toFixed(1)} (${revCount})</span>`
                : ""
            }
          </div>
          <p class="recipe-desc">${escapeHtml(desc)}</p>
        </div>
      </article>
    `;
  }

  function renderHighlightMiniCard(recipe, showViews, sectionTag) {
    const s = strings();
    const title = t(recipe.title);
    const stateObj = STATE_BY_ID[recipe.stateId];
    const stateName = stateObj ? t(stateObj.displayName) : "";
    const avg = getAverageRating(state.reviewsByRecipeId, recipe.id);
    const revCount = getReviewCount(state.reviewsByRecipeId, recipe.id);
    const views = getViewCount(state.viewCountsByRecipeId, recipe.id);

    let badgeHtml = "";
    if (avg !== null && revCount > 0) {
      badgeHtml = `<span class="rating-pill">${svgIcon("star", 12)} ${avg.toFixed(1)} (${revCount})</span>`;
    } else if (showViews && views > 0) {
      badgeHtml = `<span class="views-pill"><span style="color:var(--primary);display:inline-flex;">${svgIcon("eye", 12)}</span> ${views} ${escapeHtml(s.viewsCountSuffix)}</span>`;
    }

    const mediaHtml = recipe.image
      ? `<img src="${escapeHtml(recipe.image)}" alt="${escapeHtml(title)}" loading="lazy" decoding="async" />`
      : `<div class="neutral-placeholder"><div class="neutral-placeholder-circle" style="width:52px;height:52px;">${svgIcon("restaurant", 24)}</div></div>`;

    return `
      <button
        type="button"
        class="mini-card"
        data-action="open-recipe"
        data-id="${escapeHtml(recipe.id)}"
        data-testid="${escapeHtml(sectionTag)}_card_${escapeHtml(recipe.id)}"
      >
        <div class="mini-card-media">
          ${mediaHtml}
          <div class="mini-card-badge">${badgeHtml}</div>
        </div>
        <div class="mini-card-body">
          <div class="mini-card-title-row">
            ${dietMarkHtml(recipe.isVegetarian)}
            <span class="mini-card-title">${escapeHtml(title)}</span>
          </div>
          <span class="mini-card-state">${escapeHtml(stateName)}</span>
        </div>
      </button>
    `;
  }

  function renderHomeDynamicHtml() {
    const s = strings();
    const recipes = filterHomeRecipes({
      sectionId: state.selectedSection,
      categoryId: state.selectedCategory,
      searchQuery: state.searchQuery
    });
    const topRated = getTopRatedRecipes({
      sectionId: state.selectedSection,
      reviewsByRecipeId: state.reviewsByRecipeId,
      viewCountsByRecipeId: state.viewCountsByRecipeId
    });
    const trending = getTrendingRecipes({
      sectionId: state.selectedSection,
      favoriteIds: state.favoriteIds,
      reviewsByRecipeId: state.reviewsByRecipeId,
      viewCountsByRecipeId: state.viewCountsByRecipeId
    });

    const showHighlights = state.searchQuery.trim() === "" && !state.selectedCategory;
    const sectionSuffix =
      state.selectedSection === "veg"
        ? ` • ${s.vegetarianLabel}`
        : state.selectedSection === "non_veg"
          ? ` • ${s.nonVegetarianLabel}`
          : "";
    const activeCatObj = state.selectedCategory ? CATEGORY_BY_ID[state.selectedCategory] : null;
    const headingText = (activeCatObj ? t(activeCatObj.title) : s.recipesHeading) + sectionSuffix;

    const highlightsHtml = showHighlights
      ? `
        <section class="highlight-block" data-testid="section_top_rated">
          <div class="highlight-header">
            <span style="color: var(--secondary); display:inline-flex;">${svgIcon("star", 22)}</span>
            <h2 class="section-heading">${escapeHtml(s.topRatedHeading)}</h2>
          </div>
          ${
            topRated.length === 0
              ? `<div class="empty-hint-box">${escapeHtml(s.topRatedEmptyHint)}</div>`
              : `<div class="highlight-row">${topRated.map((r) => renderHighlightMiniCard(r, false, "top_rated")).join("")}</div>`
          }
        </section>

        <section class="highlight-block" data-testid="section_trending">
          <div class="highlight-header">
            <span style="color: var(--primary); display:inline-flex;">${svgIcon("flame", 22)}</span>
            <h2 class="section-heading">${escapeHtml(s.trendingHeading)}</h2>
          </div>
          ${
            trending.length === 0
              ? `<div class="empty-hint-box">${escapeHtml(s.trendingEmptyHint)}</div>`
              : `<div class="highlight-row">${trending.map((r) => renderHighlightMiniCard(r, true, "trending")).join("")}</div>`
          }
        </section>
      `
      : "";

    const recipesListHtml =
      recipes.length === 0
        ? `
          <div class="empty-card">
            <div class="empty-icon-circle">${svgIcon("search", 36)}</div>
            <h3 class="section-heading">${escapeHtml(s.noRecipesFoundTitle)}</h3>
            <p class="page-subtitle">${escapeHtml(s.noRecipesFoundSubtitle)}</p>
            <button type="button" class="primary-btn" data-action="reset-filters" data-testid="reset_filters_button">
              ${escapeHtml(s.resetFiltersButton)}
            </button>
          </div>
        `
        : `<div class="recipes-grid">${recipes.map(renderRecipeCard).join("")}</div>`;

    return `
      ${highlightsHtml}
      <div class="section-header-row">
        <h2 class="section-heading">${escapeHtml(headingText)}</h2>
        <span class="count-pill">${recipes.length} ${escapeHtml(s.recipesCountSuffix)}</span>
      </div>
      ${recipesListHtml}
    `;
  }

  function renderHomeScreen() {
    const s = strings();
    const categories = getCategoriesForSection(state.selectedSection);

    return `
      <div class="hero-card">
        <img src="./assets/images/img_hero_thali.jpg" alt="${escapeHtml(s.heroHeadline)}" />
        <div class="hero-scrim"></div>
        <div class="hero-overlay">
          <div class="hero-badge">${svgIcon("sparkle", 14)} <span>${escapeHtml(s.heroBadge)}</span></div>
          <div>
            <h2 class="hero-headline">${escapeHtml(s.heroHeadline)}</h2>
            <p class="hero-subtitle">${escapeHtml(s.heroSubtitle)}</p>
          </div>
        </div>
      </div>

      <div class="search-box">
        <button type="button" class="search-btn" aria-label="${escapeHtml(s.searchPlaceholder)}" data-action="focus-search" data-testid="search_button">
          ${svgIcon("search", 22)}
        </button>
        <input
          id="search-input"
          class="search-input"
          type="search"
          value="${escapeHtml(state.searchQuery)}"
          placeholder="${escapeHtml(s.searchPlaceholder)}"
          autocomplete="off"
          data-testid="search_input"
        />
        ${
          state.searchQuery
            ? `<button type="button" class="clear-search-btn" aria-label="${escapeHtml(s.clearSearchContentDescription)}" data-action="clear-search" data-testid="clear_search_button">${svgIcon("clear", 20)}</button>`
            : ""
        }
      </div>

      <section>
        <p class="section-label">${escapeHtml(s.dietarySectionHeading)}</p>
        ${renderDietarySelector()}
      </section>

      <section>
        <div class="section-header-row" style="margin-bottom: 10px;">
          <h2 class="section-heading">${escapeHtml(s.categoriesHeading)}</h2>
          <button type="button" class="outlined-action-btn" data-action="nav-tab" data-tab="states" data-testid="home_browse_states_button">
            ${svgIcon("explore", 18)}
            <span>${escapeHtml(s.exploreStatesHeading)}</span>
          </button>
        </div>
        <div class="chip-scroller">
          <button
            type="button"
            class="filter-chip ${state.selectedCategory === null ? "selected" : ""}"
            data-action="select-category"
            data-category=""
            data-testid="category_chip_all"
          >
            ${svgIcon("restaurant", 18)}
            <span>${escapeHtml(s.allCategories)}</span>
          </button>
          ${categories
            .map((cat) => {
              const selected = state.selectedCategory === cat.id;
              return `
                <button
                  type="button"
                  class="filter-chip ${selected ? "selected" : ""}"
                  data-action="select-category"
                  data-category="${escapeHtml(cat.id)}"
                  data-testid="category_chip_${escapeHtml(cat.id)}"
                >
                  <span>${escapeHtml(t(cat.title))}</span>
                </button>
              `;
            })
            .join("")}
        </div>
      </section>

      <div id="home-dynamic-area" style="display:flex; flex-direction:column; gap:16px;">
        ${renderHomeDynamicHtml()}
      </div>
    `;
  }

  function renderStatesScreen() {
    const s = strings();
    const sectionRecipes = getSectionRecipes(state.selectedSection);
    const recipes = filterStateRecipes({
      sectionId: state.selectedSection,
      stateId: state.selectedState
    });
    const activeStateObj = state.selectedState ? STATE_BY_ID[state.selectedState] : null;

    return `
      <div>
        <h2 class="page-title">${escapeHtml(s.statesTitle)}</h2>
        <p class="page-subtitle">${escapeHtml(s.statesSubtitle)}</p>
      </div>

      ${renderDietarySelector()}

      <div class="chip-scroller">
        <button
          type="button"
          class="filter-chip ${state.selectedState === null ? "selected" : ""}"
          data-action="select-state"
          data-state=""
          data-testid="state_chip_all"
        >
          ${svgIcon("public", 18)}
          <span>${escapeHtml(s.allStates)} (${sectionRecipes.length})</span>
        </button>
        ${INDIAN_STATES.map((st) => {
          const selected = state.selectedState === st.id;
          const count = sectionRecipes.filter((r) => r.stateId === st.id).length;
          return `
            <button
              type="button"
              class="filter-chip ${selected ? "selected" : ""}"
              data-action="select-state"
              data-state="${escapeHtml(st.id)}"
              data-testid="state_chip_${escapeHtml(st.id)}"
            >
              ${svgIcon("location", 17)}
              <span>${escapeHtml(t(st.displayName))} (${count})</span>
            </button>
          `;
        }).join("")}
      </div>

      ${
        activeStateObj
          ? `
            <div class="state-spotlight">
              <span style="color: var(--primary); display:inline-flex;">${svgIcon("location", 28)}</span>
              <div>
                <div class="state-spotlight-header">
                  <h3 class="state-spotlight-title">${escapeHtml(t(activeStateObj.displayName))}</h3>
                  <span class="ut-badge">${escapeHtml(activeStateObj.isUnionTerritory ? s.unionTerritoryBadge : s.stateBadge)}</span>
                </div>
                <p class="state-spotlight-note">${escapeHtml(t(activeStateObj.culinaryNote))}</p>
              </div>
            </div>
          `
          : ""
      }

      ${
        recipes.length === 0
          ? `
            <div class="empty-card">
              <div class="empty-icon-circle">${svgIcon("restaurant", 36)}</div>
              <h3 class="section-heading">${escapeHtml(s.noRecipesFoundTitle)}</h3>
              <p class="page-subtitle">${escapeHtml(s.noRecipesFoundSubtitle)}</p>
              <button type="button" class="primary-btn" data-action="select-section" data-section="all" data-testid="states_reset_section_button">
                ${escapeHtml(s.resetFiltersButton)}
              </button>
            </div>
          `
          : `<div class="recipes-grid">${recipes.map(renderRecipeCard).join("")}</div>`
      }
    `;
  }

  function renderFavouritesScreen() {
    const s = strings();
    const favRecipes = RECIPES.filter((r) => state.favoriteIds.includes(r.id));

    if (favRecipes.length === 0) {
      return `
        <div class="page-centered" style="padding-top: 24px;">
          <div class="empty-card">
            <div class="empty-icon-circle">${svgIcon("fav_outline", 38)}</div>
            <h2 class="section-heading">${escapeHtml(s.emptyFavouritesTitle)}</h2>
            <p class="page-subtitle">${escapeHtml(s.emptyFavouritesSubtitle)}</p>
            <button type="button" class="primary-btn" data-action="nav-tab" data-tab="home" data-testid="browse_recipes_button">
              ${escapeHtml(s.browseRecipesButton)}
            </button>
          </div>
        </div>
      `;
    }

    return `
      <div class="section-header-row">
        <div>
          <h2 class="page-title">${escapeHtml(s.favouritesTitle)}</h2>
          <p class="page-subtitle">${escapeHtml(s.favouritesSubtitle)}</p>
        </div>
        <span class="count-pill" style="background:var(--primary-container); color:var(--on-primary-container);">
          ${favRecipes.length} ${escapeHtml(s.recipesCountSuffix)}
        </span>
      </div>
      <div class="recipes-grid">
        ${favRecipes.map(renderRecipeCard).join("")}
      </div>
    `;
  }

  function renderAboutScreen() {
    const s = strings();
    const installHint = state.isStandalone
      ? s.installAppInstalled
      : state.deferredInstallPrompt
        ? s.installAppReady
        : s.installAppChromeHint;

    return `
      <div class="page-centered">
        <h2 class="page-title">${escapeHtml(s.aboutTitle)}</h2>

        <div class="surface-card" style="display:flex; flex-direction:column; align-items:center; text-align:center; gap:12px;">
          <div class="about-logo-lg">
            <img src="./assets/images/ic_app_logo_img.jpg" alt="${escapeHtml(s.appTitle)}" />
          </div>
          <div>
            <h3 class="section-heading">${escapeHtml(s.appTitle)}</h3>
            <p class="page-subtitle">${escapeHtml(s.aboutTagline)}</p>
          </div>
          <div class="creator-pill" data-testid="creator_badge">
            ${svgIcon("person", 18)}
            <span>${escapeHtml(s.createdByLabel)}</span>
          </div>
          <p class="page-subtitle" style="margin-top:4px;">${escapeHtml(s.aboutDescription)}</p>
        </div>

        <div class="stats-grid">
          <div class="stat-card">
            <div class="stat-value">${RECIPES.length}</div>
            <div class="stat-label">${escapeHtml(s.statsRecipesLabel)}</div>
          </div>
          <div class="stat-card">
            <div class="stat-value">${INDIAN_STATES.length}</div>
            <div class="stat-label">${escapeHtml(s.statsStatesLabel)}</div>
          </div>
          <div class="stat-card">
            <div class="stat-value">${CATEGORIES.length}</div>
            <div class="stat-label">${escapeHtml(s.statsCategoriesLabel)}</div>
          </div>
        </div>

        <div class="surface-card" style="display:flex; flex-direction:column; gap:12px;">
          <div style="display:flex; align-items:center; gap:10px;">
            <span style="color:var(--primary); display:inline-flex;">${svgIcon("translate", 22)}</span>
            <div>
              <div style="font-weight:700;">${escapeHtml(s.languageSectionTitle)}</div>
              <div class="card-tip" style="margin:0;">${escapeHtml(s.languageSectionSubtitle)}</div>
            </div>
          </div>

          ${LANGUAGES.map((lang) => {
            const selected = lang.code === state.language;
            return `
              <button
                type="button"
                class="lang-radio-card ${selected ? "selected" : ""}"
                role="radio"
                aria-checked="${selected}"
                data-action="set-lang"
                data-lang="${lang.code}"
                data-testid="about_lang_${lang.code}"
              >
                <div>
                  <div style="font-weight:700; font-size:1rem;">${escapeHtml(lang.nativeName)}</div>
                  <div style="font-size:0.82rem; color:var(--on-surface-variant);">${escapeHtml(lang.englishName)}</div>
                </div>
                <span style="color:${selected ? "var(--primary)" : "var(--outline)"}; display:inline-flex;">
                  ${svgIcon(selected ? "check_circle" : "radio_unchecked", 24)}
                </span>
              </button>
            `;
          }).join("")}
        </div>

        <div class="surface-card" style="display:flex; flex-direction:column; gap:10px;">
          <div style="display:flex; align-items:center; gap:10px;">
            <span style="color:var(--primary); display:inline-flex;">${svgIcon("install", 22)}</span>
            <div style="font-weight:700;">${escapeHtml(s.installAppTitle)}</div>
          </div>
          <p class="card-tip" style="margin:0; font-size:0.88rem;">${escapeHtml(installHint)}</p>
          ${
            state.deferredInstallPrompt && !state.isStandalone
              ? `<button type="button" class="primary-btn" data-action="trigger-install">${svgIcon("install", 18)} <span>${escapeHtml(s.installButton)}</span></button>`
              : ""
          }
        </div>

        <div class="surface-card" style="display:flex; flex-direction:column; gap:10px;" data-testid="app_updates_card">
          <div class="version-row">
            <div style="display:flex; align-items:center; gap:10px;">
              <span style="color:var(--primary); display:inline-flex;">${svgIcon("refresh", 22)}</span>
              <div style="font-weight:700;">${escapeHtml(s.appUpdatesTitle)}</div>
            </div>
            <span class="version-badge" data-testid="app_version_badge">${escapeHtml(s.appVersionLabel)} v${escapeHtml(APP_VERSION)}</span>
          </div>
          <p class="update-status-note ${state.waitingWorker ? "ready" : ""}" data-testid="update_status_text">
            ${escapeHtml(
              state.waitingWorker
                ? s.updateReadyLabel
                : state.updateStatus === "checking"
                  ? s.checkingUpdatesLabel
                  : state.updateStatus === "updating"
                    ? s.updatingLabel
                    : state.updateStatus === "up_to_date"
                      ? s.upToDateLabel
                      : state.updateStatus === "offline"
                        ? s.updateOfflineHint
                        : s.updateIdleHint
            )}
          </p>
          <p class="data-safe-note">${escapeHtml(s.dataPreservedNote)}</p>
          ${
            state.waitingWorker
              ? `<button type="button" class="primary-btn" data-action="apply-update" data-testid="about_apply_update_button">${svgIcon("refresh", 18)} <span>${escapeHtml(state.updateStatus === "updating" ? s.updatingLabel : s.updateNowButton)}</span></button>`
              : `<button type="button" class="outlined-action-btn" style="align-self:flex-start; min-height:48px; padding:8px 16px;" data-action="check-updates" data-testid="check_updates_button" ${state.updateStatus === "checking" ? "disabled" : ""}>${svgIcon("refresh", 18)} <span>${escapeHtml(state.updateStatus === "checking" ? s.checkingUpdatesLabel : s.checkUpdatesButton)}</span></button>`
          }
        </div>

        <div class="offline-card">
          <div class="offline-icon-wrap">${svgIcon("cloud_off", 22)}</div>
          <div>
            <div style="font-weight:700; font-size:0.95rem;">${escapeHtml(s.offlineReadyLabel)}</div>
            <p class="card-tip" style="margin:2px 0 0; color:inherit; opacity:0.88;">${escapeHtml(s.offlineReadyDetail)}</p>
          </div>
        </div>
      </div>
    `;
  }

  function renderRecipeDetailScreen(recipe) {
    const s = strings();
    const title = t(recipe.title);
    const desc = t(recipe.shortDescription);
    const stateObj = STATE_BY_ID[recipe.stateId];
    const catObj = CATEGORY_BY_ID[recipe.categoryId];
    const isFav = state.favoriteIds.includes(recipe.id);
    const reviews = state.reviewsByRecipeId[recipe.id] || [];
    const avg = getAverageRating(state.reviewsByRecipeId, recipe.id);
    const views = getViewCount(state.viewCountsByRecipeId, recipe.id);
    const checkedIngs = state.checkedIngredientsByRecipe[recipe.id] || [];
    const completedSteps = state.completedStepsByRecipe[recipe.id] || [];

    const mediaHtml = recipe.image
      ? `<img src="${escapeHtml(recipe.image)}" alt="${escapeHtml(title)}" /><div class="detail-hero-scrim"></div>`
      : `<div class="neutral-placeholder"><div class="neutral-placeholder-circle">${svgIcon("restaurant", 36)}</div></div>`;

    return `
      <div class="detail-hero">
        ${mediaHtml}
        <div class="detail-top-actions">
          <button type="button" class="detail-circle-btn" aria-label="${escapeHtml(s.backDesc)}" data-action="go-back" data-testid="detail_back_button">
            ${svgIcon("arrow_back", 22)}
          </button>
          <div style="display:flex; align-items:center; gap:8px;">
            ${renderLanguagePill()}
            <button
              type="button"
              class="detail-circle-btn ${isFav ? "fav-active" : ""}"
              aria-label="${escapeHtml(isFav ? s.removeFavouriteDesc : s.addFavouriteDesc)}"
              data-action="toggle-fav"
              data-id="${escapeHtml(recipe.id)}"
              data-testid="detail_fav_button"
            >
              ${svgIcon(isFav ? "fav" : "fav_outline", 22)}
            </button>
          </div>
        </div>
      </div>

      <div class="detail-body">
        <div class="badge-flow">
          <span class="pill-badge primary">${svgIcon("location", 15)} ${escapeHtml(stateObj ? t(stateObj.displayName) : "")}</span>
          <span class="pill-badge secondary">${escapeHtml(catObj ? t(catObj.title) : "")}</span>
          <span class="pill-badge ${recipe.isVegetarian ? "veg" : "nonveg"}">
            ${dietMarkHtml(recipe.isVegetarian)}
            ${escapeHtml(recipe.isVegetarian ? s.vegetarianLabel : s.nonVegetarianLabel)}
          </span>
        </div>

        <div>
          <h1 class="detail-title" data-testid="detail_recipe_title">${escapeHtml(title)}</h1>
          <p class="detail-desc" style="margin-top:8px;">${escapeHtml(desc)}</p>
        </div>

        <div class="badge-flow">
          ${
            avg !== null && reviews.length > 0
              ? `<span class="pill-badge secondary">${svgIcon("star", 15)} ${avg.toFixed(1)} • ${reviews.length} ${escapeHtml(s.reviewsCountSuffix)}</span>`
              : ""
          }
          ${
            views > 0
              ? `<span class="pill-badge neutral">${svgIcon("eye", 15)} ${views} ${escapeHtml(s.viewsCountSuffix)}</span>`
              : ""
          }
        </div>

        <div class="meta-grid">
          <div class="meta-card">
            <span style="color:var(--primary);">${svgIcon("clock", 22)}</span>
            <span class="meta-value">${recipe.prepTimeMinutes} ${escapeHtml(s.minutesUnit)}</span>
            <span class="meta-label">${escapeHtml(s.prepTimeLabel)}</span>
          </div>
          <div class="meta-card">
            <span style="color:var(--primary);">${svgIcon("flame", 22)}</span>
            <span class="meta-value">${recipe.cookTimeMinutes} ${escapeHtml(s.minutesUnit)}</span>
            <span class="meta-label">${escapeHtml(s.cookTimeLabel)}</span>
          </div>
          <div class="meta-card">
            <span style="color:var(--primary);">${svgIcon("group", 22)}</span>
            <span class="meta-value">${recipe.servings} ${escapeHtml(s.servingsUnit)}</span>
            <span class="meta-label">${escapeHtml(s.servingsLabel)}</span>
          </div>
        </div>

        <section class="surface-card">
          <h2 class="card-heading">${escapeHtml(s.ingredientsHeading)}</h2>
          <p class="card-tip">${escapeHtml(s.ingredientsTip)}</p>
          <div class="ingredient-list">
            ${recipe.ingredients
              .map((ing, idx) => {
                const checked = checkedIngs.includes(idx);
                return `
                  <button
                    type="button"
                    class="ingredient-row ${checked ? "checked" : ""}"
                    role="checkbox"
                    aria-checked="${checked}"
                    data-action="toggle-ingredient"
                    data-id="${escapeHtml(recipe.id)}"
                    data-index="${idx}"
                    data-testid="ingredient_row_${idx}"
                  >
                    <span class="check-box-ui">${checked ? svgIcon("check", 16) : ""}</span>
                    <span class="ingredient-name">${escapeHtml(t(ing.name))}</span>
                    <span class="ingredient-qty">${escapeHtml(t(ing.quantity))}</span>
                  </button>
                `;
              })
              .join("")}
          </div>
        </section>

        <section style="display:flex; flex-direction:column; gap:12px;">
          <div>
            <h2 class="card-heading">${escapeHtml(s.instructionsHeading)}</h2>
            <p class="card-tip">${escapeHtml(s.instructionsTip)}</p>
          </div>
          <div class="steps-list">
            ${recipe.steps
              .map((stepObj, idx) => {
                const done = completedSteps.includes(idx);
                return `
                  <button
                    type="button"
                    class="step-card ${done ? "done" : ""}"
                    role="checkbox"
                    aria-checked="${done}"
                    data-action="toggle-step"
                    data-id="${escapeHtml(recipe.id)}"
                    data-index="${idx}"
                    data-testid="step_card_${idx}"
                  >
                    <span class="step-circle">${done ? svgIcon("check", 18) : idx + 1}</span>
                    <div>
                      <div class="step-label">${escapeHtml(s.stepPrefix)} ${idx + 1}</div>
                      <p class="step-text">${escapeHtml(t(stepObj))}</p>
                    </div>
                  </button>
                `;
              })
              .join("")}
          </div>
        </section>

        <section style="display:flex; flex-direction:column; gap:12px;">
          <div style="display:flex; align-items:center; gap:8px;">
            <span style="color:var(--primary); display:inline-flex;">${svgIcon("review", 24)}</span>
            <h2 class="card-heading">${escapeHtml(s.ratingsAndReviewsHeading)}</h2>
          </div>

          <form id="review-form" class="surface-card" style="display:flex; flex-direction:column; gap:12px;">
            <div style="font-weight:700; font-size:1rem;">${escapeHtml(s.writeReviewHeading)}</div>
            <div class="card-tip" style="margin:0;">${escapeHtml(s.selectStarRatingLabel)}</div>

            <div class="star-picker">
              ${[1, 2, 3, 4, 5]
                .map((star) => {
                  const filled = star <= state.draftStars;
                  return `
                    <button
                      type="button"
                      class="star-btn ${filled ? "filled" : ""}"
                      aria-label="${star} / 5"
                      data-action="pick-star"
                      data-star="${star}"
                      data-testid="rate_star_${star}"
                    >
                      ${svgIcon(filled ? "star" : "star_outline", 30)}
                    </button>
                  `;
                })
                .join("")}
            </div>

            ${state.showRatingError ? `<p class="review-error">${escapeHtml(s.reviewRequiredHint)}</p>` : ""}

            <input
              id="review-name-input"
              class="text-field"
              type="text"
              value="${escapeHtml(state.draftName)}"
              placeholder="${escapeHtml(s.reviewerNamePlaceholder)}"
              data-testid="review_name_input"
            />
            <textarea
              id="review-comment-input"
              class="text-field"
              rows="3"
              placeholder="${escapeHtml(s.reviewCommentPlaceholder)}"
              data-testid="review_comment_input"
            >${escapeHtml(state.draftComment)}</textarea>

            <button type="submit" class="primary-btn full-width" data-testid="submit_review_button">
              ${escapeHtml(s.submitReviewButton)}
            </button>
          </form>

          ${
            reviews.length === 0
              ? `
                <div class="empty-hint-box" style="text-align:center; padding:20px;">
                  <div style="font-weight:700; color:var(--on-surface);">${escapeHtml(s.noReviewsYetTitle)}</div>
                  <div style="margin-top:4px;">${escapeHtml(s.noReviewsYetSubtitle)}</div>
                </div>
              `
              : reviews
                  .map((rev) => {
                    const dateStr = rev.timestampMillis
                      ? new Date(rev.timestampMillis).toLocaleDateString()
                      : "";
                    return `
                      <div class="review-card" data-testid="review_card_${escapeHtml(rev.id)}">
                        <div class="review-top">
                          <span class="review-author">${escapeHtml(rev.authorName)}</span>
                          <span class="review-date">${escapeHtml(dateStr)}</span>
                        </div>
                        <div style="display:flex; gap:2px; color:var(--secondary);">
                          ${[1, 2, 3, 4, 5]
                            .map((st) => svgIcon(st <= rev.rating ? "star" : "star_outline", 16))
                            .join("")}
                        </div>
                        ${rev.comment ? `<p style="margin:0; font-size:0.9rem; color:var(--on-surface-variant);">${escapeHtml(rev.comment)}</p>` : ""}
                      </div>
                    `;
                  })
                  .join("")
          }
        </section>
      </div>
    `;
  }

  function renderNavItems(isRail) {
    const s = strings();
    const favCount = state.favoriteIds.length;
    const tabs = [
      { id: "home", label: s.navHome, icon: "home", outline: "home_outline" },
      { id: "states", label: s.navStates, icon: "location", outline: "location_outline" },
      { id: "favourites", label: s.navFavourites, icon: "fav", outline: "fav_outline" },
      { id: "about", label: s.navAbout, icon: "info", outline: "info_outline" }
    ];

    return tabs
      .map((tab) => {
        const active = !state.detailRecipeId && state.tab === tab.id;
        const badge =
          tab.id === "favourites" && favCount > 0
            ? `<span class="nav-badge">${favCount}</span>`
            : "";
        return `
          <button
            type="button"
            class="${isRail ? "rail-item" : "nav-item"} ${active ? "active" : ""}"
            data-action="nav-tab"
            data-tab="${tab.id}"
            data-testid="nav_tab_${tab.id}"
          >
            <span class="nav-icon-pill">
              ${svgIcon(active ? tab.icon : tab.outline, 22)}
              ${badge}
            </span>
            <span>${escapeHtml(tab.label)}</span>
          </button>
        `;
      })
      .join("");
  }

  function renderApp() {
    const s = strings();
    const topBarEl = document.getElementById("top-bar");
    const offlineStripEl = document.getElementById("offline-strip");
    const updateBannerEl = document.getElementById("update-banner");
    const installBannerEl = document.getElementById("install-banner");
    const contentEl = document.getElementById("app-content");
    const bottomNavEl = document.getElementById("bottom-nav");
    const navRailEl = document.getElementById("nav-rail");
    const mainColumnEl = document.getElementById("main-column");

    const detailRecipe = state.detailRecipeId ? RECIPE_BY_ID[state.detailRecipeId] : null;
    const showChrome = !detailRecipe;

    document.title = detailRecipe
      ? `${t(detailRecipe.title)} — ${s.appTitle}`
      : s.appTitle;

    if (showChrome) {
      topBarEl.hidden = false;
      topBarEl.innerHTML = `
        <div class="top-bar-inner">
          <div class="brand-group">
            <div class="app-logo-frame">
              <img src="./assets/images/ic_app_logo_img.jpg" alt="" />
            </div>
            <h1 class="app-title">${escapeHtml(s.appTitle)}</h1>
          </div>
          ${renderLanguagePill()}
        </div>
      `;
    } else {
      topBarEl.hidden = true;
      topBarEl.innerHTML = "";
    }

    if (!state.isOnline && showChrome) {
      offlineStripEl.hidden = false;
      offlineStripEl.className = "status-bar-strip offline";
      offlineStripEl.innerHTML = `<span>${svgIcon("cloud_off", 16)}</span> <span style="flex:1;">${escapeHtml(s.offlineBannerOffline)}</span>`;
    } else {
      offlineStripEl.hidden = true;
      offlineStripEl.innerHTML = "";
    }

    if (updateBannerEl) {
      if (showChrome && state.waitingWorker && !state.updateBannerDismissed) {
        updateBannerEl.hidden = false;
        updateBannerEl.innerHTML = `
          <div class="install-banner-text">
            <span class="install-banner-title">${escapeHtml(s.updateBannerTitle)}</span>
            <span class="install-banner-sub">${escapeHtml(s.updateBannerSub)}</span>
          </div>
          <div class="install-banner-actions">
            <button type="button" class="btn-primary-sm" data-action="apply-update" data-testid="update_now_button">${escapeHtml(state.updateStatus === "updating" ? s.updatingLabel : s.updateNowButton)}</button>
            <button type="button" class="btn-icon-sm" aria-label="${escapeHtml(s.dismissLabel)}" data-action="dismiss-update" data-testid="dismiss_update_button">${svgIcon("clear", 18)}</button>
          </div>
        `;
      } else {
        updateBannerEl.hidden = true;
        updateBannerEl.innerHTML = "";
      }
    }

    if (showChrome && state.deferredInstallPrompt && !state.installDismissed && !state.isStandalone) {
      installBannerEl.hidden = false;
      installBannerEl.innerHTML = `
        <div class="install-banner-text">
          <span class="install-banner-title">${escapeHtml(s.installBannerTitle)}</span>
          <span class="install-banner-sub">${escapeHtml(s.installBannerSub)}</span>
        </div>
        <div class="install-banner-actions">
          <button type="button" class="btn-primary-sm" data-action="trigger-install">${escapeHtml(s.installButton)}</button>
          <button type="button" class="btn-icon-sm" aria-label="${escapeHtml(s.dismissLabel)}" data-action="dismiss-install">${svgIcon("clear", 18)}</button>
        </div>
      `;
    } else {
      installBannerEl.hidden = true;
      installBannerEl.innerHTML = "";
    }

    mainColumnEl.classList.toggle("detail-open", !showChrome);
    navRailEl.classList.toggle("hidden", !showChrome);
    bottomNavEl.classList.toggle("hidden", !showChrome);

    if (showChrome) {
      navRailEl.innerHTML = renderNavItems(true);
      bottomNavEl.innerHTML = renderNavItems(false);
    }

    if (detailRecipe) {
      contentEl.className = "";
      contentEl.innerHTML = renderRecipeDetailScreen(detailRecipe);
    } else {
      contentEl.className = "page-content";
      if (state.tab === "states") {
        contentEl.innerHTML = renderStatesScreen();
      } else if (state.tab === "favourites") {
        contentEl.innerHTML = renderFavouritesScreen();
      } else if (state.tab === "about") {
        contentEl.innerHTML = renderAboutScreen();
      } else {
        contentEl.innerHTML = renderHomeScreen();
      }
    }
  }

  // Global delegated event handlers (keeps typing & scrolling fast without rebinding listeners)
  document.addEventListener("click", async (event) => {
    const target = event.target.closest("[data-action]");
    if (!target) return;
    const action = target.getAttribute("data-action");

    switch (action) {
      case "set-lang":
        setLanguage(target.getAttribute("data-lang"));
        break;
      case "nav-tab":
        navigateToTab(target.getAttribute("data-tab"));
        break;
      case "open-recipe":
        openRecipe(target.getAttribute("data-id"));
        break;
      case "go-back":
        goBackFromDetail();
        break;
      case "toggle-fav":
        event.stopPropagation();
        toggleFavorite(target.getAttribute("data-id"));
        break;
      case "select-section":
        selectSection(target.getAttribute("data-section"));
        break;
      case "select-category": {
        const cat = target.getAttribute("data-category");
        selectCategory(cat || null);
        break;
      }
      case "select-state": {
        const st = target.getAttribute("data-state");
        selectState(st || null);
        break;
      }
      case "reset-filters":
        state.searchQuery = "";
        state.selectedSection = "all";
        state.selectedCategory = null;
        renderApp();
        break;
      case "focus-search": {
        const input = document.getElementById("search-input");
        if (input) input.focus();
        break;
      }
      case "clear-search":
        state.searchQuery = "";
        renderApp();
        break;
      case "toggle-ingredient":
        toggleIngredient(target.getAttribute("data-id"), Number(target.getAttribute("data-index")));
        break;
      case "toggle-step":
        toggleStep(target.getAttribute("data-id"), Number(target.getAttribute("data-index")));
        break;
      case "pick-star":
        state.draftStars = Number(target.getAttribute("data-star"));
        state.showRatingError = false;
        renderApp();
        break;
      case "trigger-install":
        if (state.deferredInstallPrompt) {
          state.deferredInstallPrompt.prompt();
          const result = await state.deferredInstallPrompt.userChoice;
          if (result && result.outcome === "accepted") {
            state.deferredInstallPrompt = null;
          }
          renderApp();
        }
        break;
      case "dismiss-install":
        state.installDismissed = true;
        renderApp();
        break;
      case "apply-update":
        applyPendingUpdate();
        break;
      case "dismiss-update":
        state.updateBannerDismissed = true;
        renderApp();
        break;
      case "check-updates":
        await checkForAppUpdates();
        break;
    }
  });

  document.addEventListener("input", (event) => {
    const el = event.target;
    if (el.id === "search-input") {
      state.searchQuery = el.value;
      const dynamicArea = document.getElementById("home-dynamic-area");
      if (dynamicArea) {
        dynamicArea.innerHTML = renderHomeDynamicHtml();
      }
      // Show/hide clear button seamlessly without disturbing focus
      const searchBox = el.closest(".search-box");
      if (searchBox) {
        const existingClear = searchBox.querySelector(".clear-search-btn");
        if (state.searchQuery && !existingClear) {
          const btn = document.createElement("button");
          btn.type = "button";
          btn.className = "clear-search-btn";
          btn.setAttribute("aria-label", strings().clearSearchContentDescription);
          btn.setAttribute("data-action", "clear-search");
          btn.setAttribute("data-testid", "clear_search_button");
          btn.innerHTML = svgIcon("clear", 20);
          searchBox.appendChild(btn);
        } else if (!state.searchQuery && existingClear) {
          existingClear.remove();
        }
      }
    } else if (el.id === "review-name-input") {
      state.draftName = el.value;
    } else if (el.id === "review-comment-input") {
      state.draftComment = el.value;
    }
  });

  document.addEventListener("submit", (event) => {
    if (event.target && event.target.id === "review-form") {
      event.preventDefault();
      if (state.detailRecipeId) {
        submitReview(state.detailRecipeId);
      }
    }
  });

  window.addEventListener("hashchange", () => {
    parseHash();
    renderApp();
  });

  window.addEventListener("beforeinstallprompt", (event) => {
    event.preventDefault();
    state.deferredInstallPrompt = event;
    renderApp();
  });

  window.addEventListener("appinstalled", () => {
    state.deferredInstallPrompt = null;
    state.isStandalone = true;
    renderApp();
  });

  function markWaitingWorkerAvailable(worker) {
    if (!worker) return;
    state.waitingWorker = worker;
    state.updateStatus = "available";
    state.updateBannerDismissed = false;
    renderApp();
  }

  function observeSwRegistration(reg) {
    if (!reg) return;
    state.swRegistration = reg;

    if (reg.waiting) {
      markWaitingWorkerAvailable(reg.waiting);
    }

    reg.addEventListener("updatefound", () => {
      const installing = reg.installing;
      if (!installing) return;

      installing.addEventListener("statechange", () => {
        if (installing.state === "installed") {
          if (navigator.serviceWorker && navigator.serviceWorker.controller) {
            markWaitingWorkerAvailable(reg.waiting || installing);
          } else {
            state.updateStatus = "up_to_date";
            renderApp();
          }
        }
      });
    });
  }

  function applyPendingUpdate() {
    const worker = state.waitingWorker || state.swRegistration?.waiting;
    if (!worker) return;
    state.updateStatus = "updating";
    state.pendingReloadAfterUpdate = true;
    renderApp();
    worker.postMessage({ type: "SKIP_WAITING" });
  }

  async function checkForAppUpdates() {
    if (!state.isOnline) {
      state.updateStatus = "offline";
      renderApp();
      return;
    }
    if (!("serviceWorker" in navigator) || !state.swRegistration) {
      state.updateStatus = "up_to_date";
      renderApp();
      return;
    }

    state.updateStatus = "checking";
    renderApp();
    try {
      await state.swRegistration.update();
      if (state.swRegistration.waiting) {
        markWaitingWorkerAvailable(state.swRegistration.waiting);
      } else if (!state.swRegistration.installing) {
        state.updateStatus = "up_to_date";
        renderApp();
      }
    } catch {
      state.updateStatus = state.isOnline ? "up_to_date" : "offline";
      renderApp();
    }
  }

  window.addEventListener("online", () => {
    state.isOnline = true;
    if (state.swRegistration) {
      state.swRegistration.update().catch(() => {});
    }
    renderApp();
  });

  window.addEventListener("offline", () => {
    state.isOnline = false;
    renderApp();
  });

  document.addEventListener("visibilitychange", () => {
    if (document.visibilityState === "visible" && state.isOnline && state.swRegistration) {
      state.swRegistration.update().catch(() => {});
    }
  });

  if ("serviceWorker" in navigator) {
    let hasReloadedForUpdate = false;
    navigator.serviceWorker.addEventListener("controllerchange", () => {
      if (state.pendingReloadAfterUpdate && !hasReloadedForUpdate) {
        hasReloadedForUpdate = true;
        window.location.reload();
      }
    });

    const registerSw = () => {
      navigator.serviceWorker
        .register("./sw.js", { updateViaCache: "none" })
        .then((reg) => {
          observeSwRegistration(reg);
        })
        .catch(() => {
          // Ignore if opened over unsupported scheme like file://
        });
    };

    if (document.readyState === "complete") {
      registerSw();
    } else {
      window.addEventListener("load", registerSw);
    }
  }

  document.documentElement.lang = state.language;
  document.documentElement.setAttribute("data-lang", state.language);
  parseHash();
  renderApp();
}
