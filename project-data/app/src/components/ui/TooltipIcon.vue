<script setup lang="ts">
import { FontAwesomeIcon } from '@fortawesome/vue-fontawesome'
import { faInfoCircle } from '@fortawesome/free-solid-svg-icons'

defineProps<{
  text: string
  placement?: 'left' | 'right'
}>()
</script>

<template>
  <span class="tooltip-icon" :class="`tooltip-${placement ?? 'right'}`">
    <FontAwesomeIcon :icon="faInfoCircle" />
    <span class="tooltip-text">{{ text }}</span>
  </span>
</template>

<style scoped>
.tooltip-icon {
  position: relative;
  display: inline-flex;
  align-items: center;
  cursor: help;
  color: var(--color-secondary);
}

.tooltip-text {
  visibility: hidden;
  opacity: 0;
  position: absolute;
  z-index: 10;
  padding: var(--spacing-sm) var(--spacing-md);
  background: var(--color-dark);
  color: #fff;
  font-size: var(--font-size-sm);
  border-radius: var(--radius);
  white-space: nowrap;
  transition: opacity var(--transition);
  pointer-events: none;
}

.tooltip-right .tooltip-text {
  left: calc(100% + 8px);
  top: 50%;
  transform: translateY(-50%);
}

.tooltip-left .tooltip-text {
  right: calc(100% + 8px);
  top: 50%;
  transform: translateY(-50%);
}

.tooltip-icon:hover .tooltip-text {
  visibility: visible;
  opacity: 1;
}
</style>
