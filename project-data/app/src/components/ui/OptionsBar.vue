<script setup lang="ts">
defineProps<{
  label: string
  items: string[]
}>()
</script>

<template>
  <div class="options-bar">
    <h4 class="options-bar__title">{{ label }}</h4>
    <div class="options-bar__items">
      <span v-for="(item, index) in items" :key="index" class="options-bar__pill">
        {{ item }}
      </span>
    </div>
  </div>
</template>

<style scoped>
.options-bar {
  background: var(--color-background-alt);
  border-radius: var(--radius);
  padding: var(--spacing-lg);
}

.options-bar__title {
  font-weight: 600;
  margin-bottom: var(--spacing-sm);
}

.options-bar__items {
  display: flex;
  flex-wrap: wrap;
  justify-content: center;
  gap: var(--spacing-sm);
}

.options-bar__pill {
  background: var(--color-background);
  border: 1px solid var(--color-border);
  border-radius: var(--radius-pill);
  padding: var(--spacing-xs) var(--spacing-sm);
  font-size: var(--font-size-sm);
}
</style>
