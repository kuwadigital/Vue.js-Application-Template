<script setup lang="ts">
import type { RadioAmountOption } from '@/types/form'
import HorizontalDivider from './HorizontalDivider.vue'
import TooltipIcon from './TooltipIcon.vue'

const model = defineModel<string>({ default: '' })

defineProps<{
  options: RadioAmountOption[]
}>()
</script>

<template>
  <div class="radio-amount-bar">
    <div v-for="(item, index) in options" :key="index" class="radio-amount-bar__item">
      <div class="radio-amount-bar__row">
        <div class="radio-amount-bar__left">
          <input
            :id="`radio-amount-${index}`"
            v-model="model"
            type="radio"
            name="radio-amount"
            :value="item.label"
          />
          <div>
            <label :for="`radio-amount-${index}`" class="radio-amount-bar__label">
              {{ item.label }}
            </label>
            <div v-if="item.leftNote" class="radio-amount-bar__note">{{ item.leftNote }}</div>
          </div>
        </div>
        <div class="radio-amount-bar__right">
          <div v-if="item.tipp" class="radio-amount-bar__badge">tipp</div>
          <div v-else class="radio-amount-bar__badge-placeholder" />
          <div class="radio-amount-bar__amount">
            <strong>{{ item.amount }}</strong>
            <span class="radio-amount-bar__note">{{ item.rightNote }}</span>
          </div>
          <TooltipIcon v-if="item.tooltip" :text="item.tooltip" />
        </div>
      </div>
      <HorizontalDivider v-if="index !== options.length - 1" />
    </div>
  </div>
</template>

<style scoped>
.radio-amount-bar__item {
  margin: var(--spacing-md) 0 var(--spacing-sm);
}

.radio-amount-bar__row {
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.radio-amount-bar__left {
  display: flex;
  align-items: center;
  gap: var(--spacing-sm);
}

.radio-amount-bar__label {
  font-weight: 600;
  cursor: pointer;
}

.radio-amount-bar__right {
  display: grid;
  grid-template-columns: 1fr 2fr 1fr;
  width: 200px;
  text-align: center;
  align-items: center;
}

.radio-amount-bar__badge {
  height: 4rem;
  width: 4rem;
  background: var(--color-success);
  border-radius: var(--radius-full);
  display: flex;
  justify-content: center;
  align-items: center;
  font-weight: 700;
  font-size: 1.2rem;
  padding: 5px;
  color: #fff;
  transform: rotate(25deg);
  text-transform: uppercase;
}

.radio-amount-bar__badge-placeholder {
  width: 4rem;
}

.radio-amount-bar__amount strong {
  font-size: 1.25rem;
  display: block;
}

.radio-amount-bar__note {
  font-size: var(--font-size-sm);
  color: var(--color-text-muted);
}

@media screen and (max-width: 600px) {
  .radio-amount-bar__right {
    width: 150px;
  }
}
</style>
