/**
 * Application Entry Point
 *
 * Vue.js Concepts Demonstrated:
 * ─────────────────────────────
 * - createApp(): Creates the Vue application instance.
 * - app.use(): Installs plugins (Pinia, custom directives).
 * - FontAwesome library setup: Global icon registration.
 * - Plugin pattern: Custom directives registered as a plugin.
 */
import { createApp } from 'vue'
import { createPinia } from 'pinia'
import { library } from '@fortawesome/fontawesome-svg-core'
import {
  faSearch,
  faBars,
  faUser,
  faPhone,
  faEnvelope,
  faCarCrash,
  faCompass,
  faInfoCircle,
} from '@fortawesome/free-solid-svg-icons'

import App from './App.vue'
import { directivesPlugin } from './plugins/directives'
import './assets/main.css'

// Register FontAwesome icons globally
library.add(faSearch, faBars, faUser, faPhone, faEnvelope, faCarCrash, faCompass, faInfoCircle)

const app = createApp(App)

// Install Pinia for state management
app.use(createPinia())

// Install custom directives (v-focus, v-click-outside)
app.use(directivesPlugin)

app.mount('#app')
