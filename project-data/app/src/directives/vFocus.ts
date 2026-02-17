import type { Directive } from 'vue'

/**
 * Custom Directive: v-focus
 *
 * Vue.js Concepts Demonstrated:
 * ─────────────────────────────
 * - Custom directives with lifecycle hooks (mounted)
 * - Direct DOM access via the element parameter
 * - nextTick-like behavior (mounted fires after DOM insert)
 *
 * Usage: <input v-focus />
 * The element receives focus automatically when mounted.
 */
export const vFocus: Directive<HTMLElement> = {
  mounted(el) {
    // mounted() is called after the element is inserted into the DOM.
    // This is the directive equivalent of onMounted() in components.
    el.focus()
  },
}
