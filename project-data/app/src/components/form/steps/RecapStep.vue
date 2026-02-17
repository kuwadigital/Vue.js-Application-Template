<script setup lang="ts">
/**
 * Component: RecapStep
 *
 * Vue.js Concepts Demonstrated:
 * ─────────────────────────────
 * - Pinia store with storeToRefs() for reading collected form data.
 * - Composable usage: useExportPdf for PDF generation.
 * - Computed property for filtering empty values.
 * - v-for with Object.entries() for dynamic key-value rendering.
 */
import { computed } from 'vue'
import { storeToRefs } from 'pinia'
import { useFormStore } from '@/stores/form'
import { useExportPdf } from '@/composables/useExportPdf'

const formStore = useFormStore()
const { exportData } = storeToRefs(formStore)
const { downloadPdf } = useExportPdf()

interface SectionData {
  [key: string]: string | number | boolean | string[]
}

function filledEntries(section: SectionData): [string, string][] {
  return Object.entries(section)
    .map(([key, value]) => {
      if (Array.isArray(value)) return value.length > 0 ? [key, value.join(', ')] : null
      if (typeof value === 'boolean') return value ? [key, 'Ja'] : null
      if (typeof value === 'number') return value > 0 ? [key, String(value)] : null
      return value ? [key, String(value)] : null
    })
    .filter((entry): entry is [string, string] => entry !== null)
}

const driverEntries = computed(() => filledEntries(exportData.value.driver))
const vehicleEntries = computed(() => filledEntries(exportData.value.vehicle))
const tariffEntries = computed(() => filledEntries(exportData.value.tariff))

function handleDownload() {
  downloadPdf(exportData.value)
}

function handleReset() {
  formStore.resetForm()
}
</script>

<template>
  <div class="recap">
    <h3 class="recap__title">Zusammenfassung</h3>
    <p class="recap__subtitle">Bitte prüfen Sie Ihre Angaben vor dem Abschluss.</p>

    <div v-if="driverEntries.length" class="recap__section">
      <h4 class="recap__section-title">Fahrer</h4>
      <div v-for="[label, value] in driverEntries" :key="label" class="recap__row">
        <span class="recap__label">{{ label }}</span>
        <span class="recap__value">{{ value }}</span>
      </div>
    </div>

    <div v-if="vehicleEntries.length" class="recap__section">
      <h4 class="recap__section-title">Fahrzeug</h4>
      <div v-for="[label, value] in vehicleEntries" :key="label" class="recap__row">
        <span class="recap__label">{{ label }}</span>
        <span class="recap__value">{{ value }}</span>
      </div>
    </div>

    <div v-if="tariffEntries.length" class="recap__section">
      <h4 class="recap__section-title">Tarif</h4>
      <div v-for="[label, value] in tariffEntries" :key="label" class="recap__row">
        <span class="recap__label">{{ label }}</span>
        <span class="recap__value">{{ value }}</span>
      </div>
    </div>

    <div
      v-if="!driverEntries.length && !vehicleEntries.length && !tariffEntries.length"
      class="recap__empty"
    >
      Keine Angaben vorhanden. Bitte füllen Sie die vorherigen Schritte aus.
    </div>

    <div class="recap__actions">
      <button class="recap__btn recap__btn--download" @click="handleDownload">
        PDF herunterladen
      </button>
      <button class="recap__btn recap__btn--reset" @click="handleReset">
        Formular zurücksetzen
      </button>
    </div>
  </div>
</template>

<style scoped>
.recap {
  max-width: 700px;
  margin: 0 auto;
}

.recap__title {
  font-weight: 700;
  margin-bottom: var(--spacing-xs);
}

.recap__subtitle {
  color: var(--color-text-muted);
  margin-bottom: var(--spacing-lg);
}

.recap__section {
  border: 1px solid var(--color-border);
  border-radius: var(--radius);
  padding: var(--spacing-md);
  margin-bottom: var(--spacing-md);
}

.recap__section-title {
  font-weight: 600;
  margin: 0 0 var(--spacing-sm);
  color: var(--color-primary);
}

.recap__row {
  display: flex;
  justify-content: space-between;
  padding: var(--spacing-xs) 0;
  border-bottom: 1px solid var(--color-bg-alt);
}

.recap__row:last-child {
  border-bottom: none;
}

.recap__label {
  font-weight: 500;
  color: var(--color-text-muted);
}

.recap__value {
  font-weight: 600;
  text-align: right;
}

.recap__empty {
  text-align: center;
  padding: var(--spacing-xl);
  color: var(--color-text-muted);
}

.recap__actions {
  display: flex;
  gap: var(--spacing-md);
  margin-top: var(--spacing-lg);
  justify-content: center;
}

.recap__btn {
  padding: 0.625rem var(--spacing-xl);
  border: none;
  border-radius: var(--radius);
  font-size: var(--font-size-base);
  font-weight: 600;
  color: var(--color-text-inverse);
  cursor: pointer;
  transition: all var(--transition);
}

.recap__btn:hover {
  transform: translateY(-1px);
  box-shadow: var(--shadow-md);
}

.recap__btn--download {
  background: var(--color-primary);
}

.recap__btn--download:hover {
  background: var(--color-primary-hover);
}

.recap__btn--reset {
  background: var(--color-secondary);
}
</style>
