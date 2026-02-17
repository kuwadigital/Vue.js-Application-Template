<script setup lang="ts">
/**
 * Component: TariffStep
 *
 * Vue.js Concepts Demonstrated:
 * ─────────────────────────────
 * - Dynamic Components (<component :is="...">): Renders different
 *   component types based on data, avoiding large v-if chains.
 * - markRaw(): Tells Vue's reactivity system to skip tracking
 *   for component definitions (performance optimization).
 * - computed() for derived layout (pairing items for desktop grid).
 * - Pinia store integration for tariff selection.
 */
import { computed, type Component, markRaw } from 'vue'
import { storeToRefs } from 'pinia'
import type { Step3Data, GreyWhiteBox } from '@/types/form'
import { useFormStore } from '@/stores/form'
import { useDevice } from '@/composables/useDevice'
import OptionsBar from '@/components/ui/OptionsBar.vue'
import FormStepHeader from '@/components/form/FormStepHeader.vue'
import RadioAmountBar from '@/components/ui/RadioAmountBar.vue'
import CheckboxGroup from '@/components/ui/CheckboxGroup.vue'
import ToggleSwitch from '@/components/ui/ToggleSwitch.vue'
import RangeSlider from '@/components/ui/RangeSlider.vue'

const props = defineProps<{
  schema: Step3Data
}>()

const { isMobile, isTablet } = useDevice()
const { formData } = storeToRefs(useFormStore())

// markRaw() prevents Vue from making these component objects reactive.
// Components are static definitions and don't need reactivity tracking.
const componentMap: Record<string, Component> = {
  checkbox: markRaw(CheckboxGroup),
  toggle: markRaw(ToggleSwitch),
  slider: markRaw(RangeSlider),
}

function getComponentProps(box: GreyWhiteBox): Record<string, unknown> {
  switch (box.component) {
    case 'checkbox':
      return { header: box.header, labels: [box.label], tooltip: box.tooltip }
    case 'toggle':
      return { label: box.label, left: box.left, right: box.right, tooltip: box.tooltip }
    case 'slider':
      return { label: box.label, range: box.range, tooltip: box.tooltip }
    default:
      return {}
  }
}

function getModelValue(box: GreyWhiteBox) {
  const key = box.storeKey as keyof typeof formData.value | undefined
  if (key && key in formData.value) {
    return formData.value[key]
  }
  return undefined
}

function setModelValue(box: GreyWhiteBox, value: unknown) {
  const key = box.storeKey as keyof typeof formData.value | undefined
  if (key && key in formData.value) {
    ;(formData.value as Record<string, unknown>)[key] = value
  }
}

const desktopPairs = computed(() => {
  const pairs: { box1: GreyWhiteBox; box2: GreyWhiteBox }[] = []
  for (let i = 0; i < props.schema.greyWhiteBoxes.length; i += 2) {
    pairs.push({
      box1: props.schema.greyWhiteBoxes[i],
      box2: props.schema.greyWhiteBoxes[i + 1],
    })
  }
  return pairs
})
</script>

<template>
  <div>
    <OptionsBar :label="schema.radioOptionsBar.label" :items="schema.radioOptionsBar.items" />
    <FormStepHeader :count="schema.formHeader.count" :label="schema.formHeader.label" />

    <div class="form-container">
      <RadioAmountBar v-model="formData.selectedTariff" :options="schema.radioOptions" />

      <!-- Mobile / Tablet: stacked layout -->
      <div v-if="isMobile || isTablet" class="tariff-boxes">
        <div
          v-for="(box, index) in schema.greyWhiteBoxes"
          :key="index"
          class="tariff-boxes__item"
          :class="{ 'tariff-boxes__item--alt': index % 2 === 0 }"
        >
          <component
            :is="componentMap[box.component]"
            v-bind="getComponentProps(box)"
            :model-value="getModelValue(box)"
            @update:model-value="setModelValue(box, $event)"
          />
        </div>
      </div>

      <!-- Desktop: paired grid layout -->
      <div v-else class="tariff-boxes">
        <div
          v-for="(pair, index) in desktopPairs"
          :key="index"
          class="tariff-boxes__row"
          :class="{ 'tariff-boxes__row--alt': index % 2 === 0 }"
        >
          <div class="tariff-boxes__col">
            <component
              :is="componentMap[pair.box1.component]"
              v-bind="getComponentProps(pair.box1)"
              :model-value="getModelValue(pair.box1)"
              @update:model-value="setModelValue(pair.box1, $event)"
            />
          </div>
          <div class="tariff-boxes__col">
            <component
              :is="componentMap[pair.box2.component]"
              v-bind="getComponentProps(pair.box2)"
              :model-value="getModelValue(pair.box2)"
              @update:model-value="setModelValue(pair.box2, $event)"
            />
          </div>
        </div>
      </div>
    </div>
  </div>
</template>

<style scoped>
.tariff-boxes__item {
  padding: var(--spacing-sm) var(--spacing-md);
  border-radius: var(--radius);
}

.tariff-boxes__item--alt {
  background: var(--color-bg-alt);
}

.tariff-boxes__row {
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding: var(--spacing-sm) var(--spacing-md);
  border-radius: var(--radius);
}

.tariff-boxes__row--alt {
  background: var(--color-bg-alt);
}

.tariff-boxes__col {
  width: 48%;
}
</style>
