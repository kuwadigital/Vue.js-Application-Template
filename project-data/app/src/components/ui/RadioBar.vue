<script setup lang="ts">
import type { RadioBarData } from '@/types/form'

const model = defineModel<string>({ default: '' })

withDefaults(
  defineProps<{
    data: RadioBarData
    name?: string
  }>(),
  {
    name: 'radio-bar',
  },
)
</script>

<template>
  <div class="radio-bar">
    <div class="radio-bar__option">
      <input :id="data.label1" v-model="model" type="radio" :name="name" :value="data.label1" />
      <label :for="data.label1">{{ data.label1 }}</label>
    </div>
    <div class="radio-bar__option">
      <input :id="data.label2" v-model="model" type="radio" :name="name" :value="data.label2" />
      <label :for="data.label2">{{ data.label2 }}</label>
    </div>
    <span class="radio-bar__link">{{ data.text1 }}</span>
    <span class="radio-bar__link">{{ data.text2 }}</span>
  </div>
</template>

<style scoped>
.radio-bar {
  display: flex;
  flex-wrap: wrap;
  justify-content: space-around;
  align-items: center;
  padding: var(--spacing-md) var(--spacing-xl);
  background: var(--color-background-alt);
  border-radius: var(--radius);
}

.radio-bar__option {
  display: flex;
  align-items: center;
  gap: var(--spacing-xs);
}

.radio-bar__option label {
  cursor: pointer;
  margin: 0;
}

.radio-bar__link {
  padding-bottom: 1px;
  border-bottom: 1px solid var(--color-dark);
  cursor: pointer;
}
</style>
