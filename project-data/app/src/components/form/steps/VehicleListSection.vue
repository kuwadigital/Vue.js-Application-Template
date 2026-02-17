<script setup lang="ts">
import { storeToRefs } from 'pinia'
import type { FirstSectionData } from '@/types/form'
import { useFormStore } from '@/stores/form'
import InputField from '@/components/ui/InputField.vue'

defineProps<{
  data: FirstSectionData
}>()

const { formData } = storeToRefs(useFormStore())
</script>

<template>
  <div>
    <InputField
      v-model="formData.brand"
      :label="data.input1"
      placeholder="Bitte eingeben oder auswahlen"
    />
    <InputField
      v-model="formData.model"
      :label="data.input2"
      placeholder="Bitte eingeben oder auswahlen"
    />
    <InputField
      v-model="formData.engine"
      :label="data.input3"
      placeholder="Bitte eingeben oder auswahlen"
    />
    <InputField
      v-model="formData.firstRegistration"
      :label="data.input4"
      placeholder="Bitte eingeben oder auswahlen"
      type="date"
    />
    <InputField
      v-model="formData.holderRegistration"
      :label="data.input5"
      placeholder="Bitte eingeben oder auswahlen"
      type="date"
    />
    <InputField
      v-model="formData.hsnTsn"
      :label="data.input6"
      placeholder="Bitte eingeben oder auswahlen"
    />
  </div>
</template>
