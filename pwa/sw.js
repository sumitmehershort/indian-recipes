const APP_VERSION = "1.1.0";
const CACHE_PREFIX = "indian-recipes-pwa-";
const CACHE_NAME = `${CACHE_PREFIX}v${APP_VERSION}`;

const PRECACHE_ASSETS = [
  "./",
  "./index.html",
  "./styles.css",
  "./app.js",
  "./recipes-data.js",
  "./manifest.webmanifest",
  "./icons/icon-192.png",
  "./icons/icon-512.png",
  "./icons/icon-maskable-512.png",
  "./assets/fonts/playfair_display.ttf",
  "./assets/fonts/plus_jakarta_sans.ttf",
  "./assets/fonts/noto_sans_devanagari.ttf",
  "./assets/images/ic_app_logo_img.jpg",
  "./assets/images/img_hero_thali.jpg",
  "./assets/images/img_dish_aloo_paratha.jpg",
  "./assets/images/img_dish_andaman_prawn.jpg",
  "./assets/images/img_dish_appam_stew.jpg",
  "./assets/images/img_dish_bajra_khichdi.jpg",
  "./assets/images/img_dish_bhutte_ka_kees.jpg",
  "./assets/images/img_dish_biryani.jpg",
  "./assets/images/img_dish_bisi_bele_bath.jpg",
  "./assets/images/img_dish_butter_chicken.jpg",
  "./assets/images/img_dish_chamthong.jpg",
  "./assets/images/img_dish_chana_madra.jpg",
  "./assets/images/img_dish_chhena_poda.jpg",
  "./assets/images/img_dish_chicken_biryani.jpg",
  "./assets/images/img_dish_chicken_momos.jpg",
  "./assets/images/img_dish_chicken_thukpa.jpg",
  "./assets/images/img_dish_chole_bhature.jpg",
  "./assets/images/img_dish_curry.jpg",
  "./assets/images/img_dish_dal_baati_churma.jpg",
  "./assets/images/img_dish_dhuska.jpg",
  "./assets/images/img_dish_dosa.jpg",
  "./assets/images/img_dish_egg_roast.jpg",
  "./assets/images/img_dish_faraa.jpg",
  "./assets/images/img_dish_filter_coffee.jpg",
  "./assets/images/img_dish_goan_prawn_curry.jpg",
  "./assets/images/img_dish_gongura_pachadi.jpg",
  "./assets/images/img_dish_gulab_jamun.jpg",
  "./assets/images/img_dish_jadoh.jpg",
  "./assets/images/img_dish_kafuli.jpg",
  "./assets/images/img_dish_kahwa.jpg",
  "./assets/images/img_dish_kanda_poha.jpg",
  "./assets/images/img_dish_keema_pav.jpg",
  "./assets/images/img_dish_khaman_dhokla.jpg",
  "./assets/images/img_dish_ladakhi_thukpa.jpg",
  "./assets/images/img_dish_litti_chokha.jpg",
  "./assets/images/img_dish_mango_lassi.jpg",
  "./assets/images/img_dish_masala_chai.jpg",
  "./assets/images/img_dish_masor_tenga.jpg",
  "./assets/images/img_dish_mizo_bai.jpg",
  "./assets/images/img_dish_modak.jpg",
  "./assets/images/img_dish_mui_borok.jpg",
  "./assets/images/img_dish_naga_pork.jpg",
  "./assets/images/img_dish_rajma_chawal.jpg",
  "./assets/images/img_dish_rasgulla.jpg",
  "./assets/images/img_dish_rogan_josh.jpg",
  "./assets/images/img_dish_samosa.jpg",
  "./assets/images/img_dish_tandoori_chicken.jpg",
  "./assets/images/img_dish_tuna_curry.jpg",
  "./assets/images/img_dish_ubadiyu.jpg"
];

self.addEventListener("install", (event) => {
  event.waitUntil(
    (async () => {
      const cache = await caches.open(CACHE_NAME);
      const requests = PRECACHE_ASSETS.map(
        (assetUrl) => new Request(assetUrl, { cache: "reload" })
      );
      await cache.addAll(requests);
      // Activate immediately only on fresh first install; otherwise wait for user confirmation
      if (!self.registration.active) {
        await self.skipWaiting();
      }
    })()
  );
});

self.addEventListener("activate", (event) => {
  event.waitUntil(
    (async () => {
      const keys = await caches.keys();
      await Promise.all(
        keys
          .filter((key) => key.startsWith(CACHE_PREFIX) && key !== CACHE_NAME)
          .map((oldKey) => caches.delete(oldKey))
      );
      await self.clients.claim();
    })()
  );
});

self.addEventListener("message", (event) => {
  const payload = event.data;
  if (!payload || typeof payload !== "object") return;

  if (payload.type === "SKIP_WAITING") {
    self.skipWaiting();
    return;
  }

  if (payload.type === "GET_VERSION") {
    const reply = {
      type: "SW_VERSION",
      version: APP_VERSION,
      cacheName: CACHE_NAME
    };
    if (event.ports && event.ports[0]) {
      event.ports[0].postMessage(reply);
    } else if (event.source && typeof event.source.postMessage === "function") {
      event.source.postMessage(reply);
    }
  }
});

self.addEventListener("fetch", (event) => {
  if (event.request.method !== "GET") return;

  const requestUrl = new URL(event.request.url);
  if (requestUrl.origin !== self.location.origin) return;

  // Never serve sw.js from runtime cache so browser update checks stay fresh
  if (requestUrl.pathname.endsWith("/sw.js")) return;

  if (event.request.mode === "navigate") {
    event.respondWith(
      caches.match("./index.html", { ignoreSearch: true }).then((cached) => {
        if (cached) return cached;
        return fetch(event.request)
          .then((networkResponse) => {
            if (networkResponse && networkResponse.status === 200 && networkResponse.type === "basic") {
              const clone = networkResponse.clone();
              caches.open(CACHE_NAME).then((cache) => cache.put("./index.html", clone));
            }
            return networkResponse;
          })
          .catch(() => caches.match("./index.html", { ignoreSearch: true }));
      })
    );
    return;
  }

  event.respondWith(
    caches.match(event.request).then((cachedResponse) => {
      if (cachedResponse) {
        return cachedResponse;
      }
      return fetch(event.request).then((networkResponse) => {
        if (networkResponse && networkResponse.status === 200 && networkResponse.type === "basic") {
          const clone = networkResponse.clone();
          caches.open(CACHE_NAME).then((cache) => cache.put(event.request, clone));
        }
        return networkResponse;
      });
    })
  );
});
