<script setup lang="ts">
import TooltipIcon from './TooltipIcon.vue'

const model = defineModel<number>({ default: 0 })

defineProps<{
  label1: string
  label2: string
  tooltip?: string
}>()
</script>

<template>
  <div class="radio-tabs">
    <div class="radio-tabs__buttons">
      <button
        :class="['radio-tabs__btn', { 'radio-tabs__btn--active': model === 0 }]"
        @click="model = 0"
      >
        {{ label1 }}
      </button>
      <button
        :class="['radio-tabs__btn', { 'radio-tabs__btn--active': model === 1 }]"
        @click="model = 1"
      >
        {{ label2 }}
      </button>
    </div>
    <TooltipIcon v-if="tooltip" :text="tooltip" />
  </div>
</template>

<style scoped>
.radio-tabs {
  display: flex;
  justify-content: space-around;
  align-items: center;
  padding: var(--spacing-sm) 0;
  text-align: center;
}

.radio-tabs__buttons {
  display: flex;
  justify-content: center;
  align-items: center;
  flex-wrap: wrap;
  gap: var(--spacing-sm);
}

.radio-tabs__btn {
  padding: var(--spacing-sm) var(--spacing-lg);
  border: none;
  border-radius: var(--radius);
  font-weight: 600;
  font-size: var(--font-size-base);
  background: var(--color-secondary);
  color: #fff;
  transition: background var(--transition);
}

.radio-tabs__btn--active {
  background: #42b883;
}

.radio-tabs__btn:hover {
  opacity: 0.9;
}
</style>
