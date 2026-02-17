<script setup lang="ts">
/**
 * Component: RangeSlider
 *
 * Vue.js Concepts Demonstrated:
 * ─────────────────────────────
 * - defineModel(): Enables v-model binding on this component.
 * - Computed label display based on model value and range array.
 */
import TooltipIcon from './TooltipIcon.vue'

const model = defineModel<number>({ default: 0 })

defineProps<{
  label: string
  range: string[]
  tooltip?: string
}>()
</script>

<template>
  <div class="range-slider">
    <div class="range-slider__header">
      <label class="range-slider__label" :for="label">{{ label }}</label>
      <TooltipIcon v-if="tooltip" :text="tooltip" />
    </div>
    <div class="range-slider__labels">
      <span v-for="(r, index) in range" :key="index" :class="{ active: model === index }">
        {{ r }}
      </span>
    </div>
    <input
      :id="label"
      v-model.number="model"
      type="range"
      class="range-slider__input"
      :min="0"
      :max="range.length - 1"
    />
  </div>
</template>

<style scoped>
.range-slider {
  margin-bottom: var(--spacing-md);
}

.range-slider__header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: var(--spacing-xs);
}

.range-slider__label {
  font-weight: 600;
}

.range-slider__labels {
  display: flex;
  justify-content: space-between;
  font-size: var(--font-size-sm);
  color: var(--color-text-muted);
  margin-bottom: var(--spacing-xs);
}

.range-slider__labels .active {
  color: var(--color-primary);
  font-weight: 600;
}

.range-slider__input {
  width: 100%;
  accent-color: var(--color-primary);
  cursor: pointer;
}
</style>
