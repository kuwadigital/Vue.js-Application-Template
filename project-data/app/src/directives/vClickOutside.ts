import type { Directive } from 'vue'

/**
 * Custom Directive: v-click-outside
 *
 * Vue.js Concepts Demonstrated:
 * ─────────────────────────────
 * - Directive with mounted + unmounted hooks (full lifecycle)
 * - Event listener cleanup to prevent memory leaks
 * - Binding.value to receive a callback function
 * - WeakMap for storing per-element handlers (no memory leaks)
 *
 * Usage: <div v-click-outside="handleClose">...</div>
 */

const handlers = new WeakMap<HTMLElement, (e: Event) => void>()

export const vClickOutside: Directive<HTMLElement, () => void> = {
  mounted(el, binding) {
    const handler = (event: Event) => {
      // Check if the click target is outside the element
      if (!el.contains(event.target as Node)) {
        binding.value()
      }
    }
    handlers.set(el, handler)
    // Use capture phase to catch events before they bubble
    document.addEventListener('click', handler, true)
  },

  unmounted(el) {
    const handler = handlers.get(el)
    if (handler) {
      document.removeEventListener('click', handler, true)
      handlers.delete(el)
    }
  },
}
