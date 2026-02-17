<script setup lang="ts">
import { storeToRefs } from 'pinia'
import type { SecondSectionData } from '@/types/form'
import { useFormStore } from '@/stores/form'
import ToggleSwitch from '@/components/ui/ToggleSwitch.vue'
import InputField from '@/components/ui/InputField.vue'
import RangeSlider from '@/components/ui/RangeSlider.vue'

defineProps<{
  data: SecondSectionData
}>()

const { formData } = storeToRefs(useFormStore())
</script>

<template>
  <div>
    <div class="vehicle-details__top">
      <h5 class="vehicle-details__title">{{ data.title }}</h5>
      <p class="vehicle-details__link">{{ data.text }}</p>
    </div>

    <div class="vehicle-details__box">
      <div v-for="(item, index) in data.box1.left" :key="index" class="vehicle-details__row">
        <span class="vehicle-details__key vehicle-details__key--narrow">{{ item }}</span>
        <span>{{
          index === 0
            ? formData.brand || data.box1.right[index]
            : index === 1
              ? formData.model || data.box1.right[index]
              : index === 2
                ? formData.engine || data.box1.right[index]
                : index === 3
                  ? formData.hsnTsn || data.box1.right[index]
                  : data.box1.right[index]
        }}</span>
      </div>
    </div>

    <div class="vehicle-details__box">
      <div v-for="(item, index) in data.box2.left" :key="index" class="vehicle-details__row">
        <span class="vehicle-details__key vehicle-details__key--wide">{{ item }}</span>
        <span>{{
          index === 0
            ? formData.firstRegistration || data.box2.right[index]
            : index === 1
              ? formData.holderRegistration || data.box2.right[index]
              : data.box2.right[index]
        }}</span>
      </div>
      <ToggleSwitch
        v-if="data.box2.toggle"
        v-model="formData.accompaniedDrivingVehicle"
        :label="data.box2.toggle.label"
        :left="data.box2.toggle.left"
        :right="data.box2.toggle.right"
        :simple="true"
      />
    </div>

    <InputField v-model="formData.damageClass" :label="data.input1" :placeholder="data.input1" />
    <InputField v-model="formData.kaskoClass" :label="data.input2" :placeholder="data.input2" />

    <RangeSlider
      v-model="formData.annualMileage"
      :label="data.slider.label"
      :range="data.slider.range"
      :tooltip="data.slider.tooltip"
    />
  </div>
</template>

<style scoped>
.vehicle-details__top {
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.vehicle-details__title {
  font-weight: 700;
  margin: 0;
}

.vehicle-details__link {
  padding-bottom: 1px;
  border-bottom: 1px solid var(--color-dark);
  margin: 0;
  cursor: pointer;
}

.vehicle-details__box {
  border: 1px solid var(--color-border);
  border-radius: var(--radius);
  padding: var(--spacing-md);
  margin: var(--spacing-sm) 0;
}

.vehicle-details__row {
  display: flex;
  padding: var(--spacing-xs) 0;
}

.vehicle-details__key {
  flex-shrink: 0;
}

.vehicle-details__key--narrow {
  width: 100px;
}

.vehicle-details__key--wide {
  width: 200px;
}
</style>
