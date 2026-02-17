<script setup lang="ts">
/**
 * Component: ToggleSwitch
 *
 * Vue.js Concepts Demonstrated:
 * ─────────────────────────────
 * - defineModel(): Two-way binding with parent via v-model.
 * - withDefaults(): Default values for optional typed props.
 * - Conditional rendering with v-if for optional tooltip.
 * - Scoped CSS with custom toggle slider built from scratch.
 */
import TooltipIcon from './TooltipIcon.vue'

const model = defineModel<boolean>({ default: false })

const props = withDefaults(
  defineProps<{
    label: string
    left: string
    right: string
    tooltip?: string
    simple?: boolean
    tooltipAlignment?: 'end' | 'mid'
  }>(),
  {
    tooltip: undefined,
    simple: false,
    tooltipAlignment: 'end',
  },
)
</script>

<template>
  <div class="toggle-switch">
    <div
      class="toggle-switch__header"
      :class="{ 'toggle-switch__header--spaced': props.tooltipAlignment === 'end' }"
    >
      <label :class="{ 'toggle-switch__label--bold': !props.simple }">
        {{ props.label }}
      </label>
      <TooltipIcon
        v-if="props.tooltip"
        :text="props.tooltip"
        :class="{ 'toggle-switch__tooltip--mid': props.tooltipAlignment === 'mid' }"
      />
    </div>
    <div class="toggle-switch__control">
      <span class="toggle-switch__option">{{ props.left }}</span>
      <label class="toggle-switch__track">
        <input v-model="model" type="checkbox" />
        <span class="toggle-switch__slider" />
      </label>
      <span class="toggle-switch__option">{{ props.right }}</span>
    </div>
  </div>
</template>

<style scoped>
.toggle-switch {
  margin-bottom: var(--spacing-md);
}

.toggle-switch__header {
  display: flex;
  align-items: center;
  gap: var(--spacing-sm);
  margin-bottom: var(--spacing-xs);
}

.toggle-switch__header--spaced {
  justify-content: space-between;
}

.toggle-switch__label--bold {
  font-weight: 600;
}

.toggle-switch__tooltip--mid {
  padding-left: var(--spacing-xl);
}

.toggle-switch__control {
  display: flex;
  align-items: center;
  gap: var(--spacing-sm);
}

.toggle-switch__option {
  font-size: var(--font-size-sm);
}

.toggle-switch__track {
  position: relative;
  display: inline-block;
  width: 44px;
  height: 24px;
  cursor: pointer;
}

.toggle-switch__track input {
  opacity: 0;
  width: 0;
  height: 0;
}

.toggle-switch__slider {
  position: absolute;
  inset: 0;
  background: var(--color-border);
  border-radius: 24px;
  transition: background var(--transition);
}

.toggle-switch__slider::before {
  content: '';
  position: absolute;
  height: 18px;
  width: 18px;
  left: 3px;
  bottom: 3px;
  background: #fff;
  border-radius: var(--radius-full);
  transition: transform var(--transition);
}

.toggle-switch__track input:checked + .toggle-switch__slider {
  background: var(--color-primary);
}

.toggle-switch__track input:checked + .toggle-switch__slider::before {
  transform: translateX(20px);
}
</style>
