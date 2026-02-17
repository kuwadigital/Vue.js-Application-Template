<script setup lang="ts">
/**
 * Component: VehicleStep
 *
 * Vue.js Concepts Demonstrated:
 * ─────────────────────────────
 * - Conditional rendering (v-if) for section switching.
 * - Props for configuring which sub-section to display.
 * - Component composition with child section components.
 * - Pinia store binding via storeToRefs + computed for type bridging.
 */
import { computed } from 'vue'
import { storeToRefs } from 'pinia'
import type { Step2Data } from '@/types/form'
import { useFormStore } from '@/stores/form'
import RadioBar from '@/components/ui/RadioBar.vue'
import RadioTabs from '@/components/ui/RadioTabs.vue'
import FormStepHeader from '@/components/form/FormStepHeader.vue'
import VehicleListSection from './VehicleListSection.vue'
import VehicleDetailsSection from './VehicleDetailsSection.vue'

defineProps<{
  schema: Step2Data
  showFirstSection?: boolean
  showSecondSection?: boolean
}>()

const { formData } = storeToRefs(useFormStore())

/** Bridge between store string ('list'|'hsn') and RadioTabs numeric index (0|1) */
const tabIndex = computed({
  get: () => (formData.value.vehicleSelectionMethod === 'hsn' ? 1 : 0),
  set: (v: number) => {
    formData.value.vehicleSelectionMethod = v === 1 ? 'hsn' : 'list'
  },
})
</script>

<template>
  <div>
    <RadioBar v-model="formData.insuranceType" :data="schema.radioBar" name="insurance-vehicle" />
    <FormStepHeader :count="schema.formHeader.count" :label="schema.formHeader.label" />

    <div class="form-container">
      <RadioTabs
        v-model="tabIndex"
        :label1="schema.tabs.label1"
        :label2="schema.tabs.label2"
        :tooltip="schema.tabs.tooltip"
      />
      <VehicleListSection v-if="showFirstSection" :data="schema.firstSection" />
      <VehicleDetailsSection v-if="showSecondSection" :data="schema.secondSection" />
    </div>
  </div>
</template>
