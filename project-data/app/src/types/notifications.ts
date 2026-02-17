/**
 * Notification System Types
 *
 * Vue.js Concept: TypeScript Integration
 * Strong typing ensures compile-time safety for the notification store
 * and all components that consume notification data.
 */

export type NotificationType = 'success' | 'error' | 'warning' | 'info'

export interface Notification {
  id: string
  type: NotificationType
  title: string
  message?: string
  duration?: number
}
