const CACHE_NAME = "khudhu-anni-v1.3.3";
const ASSETS = [
  "./", "./index.html", "./manifest.json",
  "./icons/icon-192.png", "./icons/icon-512.png", "./icons/icon-maskable-512.png",
  "./img/splash_bg.jpg", "./img/mataf.jpg", "./img/masa.jpg", "./img/mashair.jpg",
  "./audio/manasik_talbiyah.mp3", "./audio/manasik_hajar.mp3",
  "./audio/manasik_safa.mp3", "./audio/manasik_arafah.mp3",
  "./audio/manasik_ramy.mp3", "./audio/manasik_tawaf_note.mp3",
  "./audio/sim_miqat_ar.mp3", "./audio/sim_tawaf_start_ar.mp3",
  "./audio/sim_tawaf_hijr_ar.mp3", "./audio/sim_tawaf_end_ar.mp3",
  "./audio/sim_sai_full_ar.mp3", "./audio/sim_sai_safa_ar.mp3",
  "./audio/sim_sai_marwah_ar.mp3", "./audio/sim_hajj_sites_ar.mp3",
  "./audio/hajj_d8_ar.mp3", "./audio/hajj_d9_ar.mp3",
  "./audio/hajj_d9n_ar.mp3", "./audio/hajj_d10_ar.mp3",
  "./audio/hajj_d11_ar.mp3", "./audio/hajj_d14_ar.mp3"
];
self.addEventListener("install", e => { e.waitUntil(caches.open(CACHE_NAME).then(c => c.addAll(ASSETS))); self.skipWaiting(); });
self.addEventListener("activate", e => { e.waitUntil(caches.keys().then(ks => Promise.all(ks.filter(k => k !== CACHE_NAME).map(k => caches.delete(k))))); self.clients.claim(); });
self.addEventListener("fetch", e => { e.respondWith(caches.match(e.request).then(r => r || fetch(e.request))); });
