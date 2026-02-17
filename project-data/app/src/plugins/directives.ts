import type { App } from 'vue'
import { vFocus } from '@/directives/vFocus'
import { vClickOutside } from '@/directives/vClickOutside'

/**
 * Vue Plugin: Custom Directives
 *
 * Vue.js Concepts Demonstrated:
 * ─────────────────────────────
 * - Plugin pattern with install() function
 * - app.directive() for global directive registration
 * - Centralized directive management
 *
 * Registered in main.ts via app.use(directivesPlugin)
 */
export const directivesPlugin = {
  install(app: App) {
    app.directive('focus', vFocus)
    app.directive('click-outside', vClickOutside)
  },
}
