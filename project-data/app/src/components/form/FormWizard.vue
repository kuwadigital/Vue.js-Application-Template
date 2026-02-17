<script setup lang="ts">
import type { FormSchema } from '@/types/form'
import StepperWizard from '@/components/ui/StepperWizard.vue'
import DriverStep from './steps/DriverStep.vue'
import VehicleStep from './steps/VehicleStep.vue'
import TariffStep from './steps/TariffStep.vue'
import RecapStep from './steps/RecapStep.vue'

const props = defineProps<{
  schema: FormSchema
}>()

const stepperOptions = {
  headers: [
    { title: props.schema.stepper.steps[0].title },
    { title: props.schema.stepper.steps[1].title },
    { title: 'hidden' },
    { title: props.schema.stepper.steps[2].title },
    { title: props.schema.stepper.steps[3].title },
  ],
  prevText: props.schema.formButtons.back,
  nextText: props.schema.formButtons.next,
}
</script>

<template>
  <StepperWizard
    :options="stepperOptions"
    :header="props.schema.header"
    :money="props.schema.money"
  >
    <template #step-1>
      <DriverStep :schema="props.schema.step1" />
    </template>

    <template #step-2>
      <VehicleStep :schema="props.schema.step2" :show-first-section="true" />
    </template>

    <template #step-3>
      <VehicleStep :schema="props.schema.step2" :show-second-section="true" />
    </template>

    <template #step-4>
      <TariffStep :schema="props.schema.step3" />
    </template>

    <template #step-5>
      <RecapStep />
    </template>
  </StepperWizard>
</template>
