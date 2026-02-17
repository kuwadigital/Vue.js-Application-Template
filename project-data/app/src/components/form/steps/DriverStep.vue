<script setup lang="ts">
/**
 * Component: DriverStep
 *
 * Vue.js Concepts Demonstrated:
 * ─────────────────────────────
 * - Pinia store with storeToRefs() for reactive form data binding.
 * - Composable usage: useFormValidation for field-level validation.
 * - watch() for reactive validation (validates on data change).
 * - v-model on custom components (InputField, ToggleSwitch, etc.)
 *   powered by defineModel() in child components.
 */
import { watch } from 'vue'
import { storeToRefs } from 'pinia'
import type { Step1Data } from '@/types/form'
import { useFormStore } from '@/stores/form'
import { useFormValidation, required, postalCode } from '@/composables/useFormValidation'
import RadioBar from '@/components/ui/RadioBar.vue'
import FormStepHeader from '@/components/form/FormStepHeader.vue'
import CheckboxToggle from '@/components/ui/CheckboxToggle.vue'
import CheckboxGroup from '@/components/ui/CheckboxGroup.vue'
import RadioGroup from '@/components/ui/RadioGroup.vue'
import ToggleSwitch from '@/components/ui/ToggleSwitch.vue'
import InputField from '@/components/ui/InputField.vue'

defineProps<{
  schema: Step1Data
}>()

const formStore = useFormStore()
// storeToRefs() extracts reactive refs from the store
// so they can be used with v-model directly
const { formData } = storeToRefs(formStore)

const { errors, validate } = useFormValidation()

// watch() with a getter function: re-validates whenever postalCode changes
watch(
  () => formData.value.postalCode,
  (value) => {
    if (value) validate('postalCode', value, [required, postalCode])
  },
)
</script>

<template>
  <div>
    <RadioBar v-model="formData.insuranceType" :data="schema.radioBar" name="insurance-driver" />
    <FormStepHeader :count="schema.formHeader.count" :label="schema.formHeader.label" />

    <div class="form-container">
      <CheckboxToggle v-model="formData.primaryDriver" :label="schema.checkbox1.label1">
        <InputField v-model="formData.driverName" placeholder="Name" />
        <InputField v-model="formData.driverBirthYear" type="date" placeholder="Geburtsjahr" />
      </CheckboxToggle>

      <CheckboxGroup
        v-model="formData.additionalDrivers"
        :labels="[schema.checkbox1.label2, schema.checkbox1.label3]"
      />

      <RadioGroup
        v-model="formData.customerGroup"
        :header="schema.radioButton.header"
        :labels="schema.radioButton.labels"
        name="customerGroup"
      />

      <ToggleSwitch
        v-model="formData.accompaniedDriving"
        :label="schema.toggle.label"
        :left="schema.toggle.left"
        :right="schema.toggle.right"
        :tooltip="schema.toggle.tooltip"
        tooltip-alignment="mid"
      />

      <RadioGroup
        v-model="formData.housingType"
        :header="schema.checkbox2.header"
        :labels="[schema.checkbox2.label1, schema.checkbox2.label2]"
        name="housingType"
      />

      <InputField
        v-model="formData.postalCode"
        :label="schema.inputBox.label"
        :placeholder="schema.inputBox.label"
        :error="errors.postalCode"
      />
    </div>
  </div>
</template>
