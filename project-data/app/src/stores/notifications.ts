import { defineStore } from 'pinia'
import { ref } from 'vue'
import type { Notification, NotificationType } from '@/types/notifications'

/**
 * Pinia Store: useNotificationStore
 *
 * Vue.js Concepts Demonstrated:
 * ─────────────────────────────
 * - Store used with Teleport (rendered outside component tree)
 * - Store used with TransitionGroup (animated list)
 * - setTimeout for auto-dismiss (managed lifecycle)
 * - Unique ID generation for list rendering :key
 */
export const useNotificationStore = defineStore('notifications', () => {
  const items = ref<Notification[]>([])

  let counter = 0

  /**
   * Add a notification. It will auto-dismiss after `duration` ms.
   * Default duration: 4000ms. Set to 0 for persistent notifications.
   */
  function add(options: {
    type: NotificationType
    title: string
    message?: string
    duration?: number
  }) {
    const id = `notif-${++counter}`
    const duration = options.duration ?? 4000
    const notification: Notification = { id, ...options, duration }

    items.value.push(notification)

    if (duration > 0) {
      setTimeout(() => remove(id), duration)
    }
  }

  function remove(id: string) {
    const index = items.value.findIndex((n) => n.id === id)
    if (index !== -1) {
      items.value.splice(index, 1)
    }
  }

  function clear() {
    items.value = []
  }

  return { items, add, remove, clear }
})
