import { defineStore } from 'pinia'
import { ref, reactive, computed, watch } from 'vue'
import { useNotificationStore } from './notifications'

/**
 * Pinia Store: useFormStore
 *
 * Vue.js Concepts Demonstrated:
 * ─────────────────────────────
 * - defineStore() with Setup Syntax (Composition API style)
 * - ref() and reactive() for store state
 * - computed() for derived getters
 * - watch() for side effects (localStorage persistence)
 * - Store composition (importing another store)
 * - $reset equivalent via manual reset function
 *
 * This store manages the entire multi-step form lifecycle:
 * navigation, data collection, validation state, and persistence.
 */
export const useFormStore = defineStore('form', () => {
  // ─── Navigation State ───
  const currentStep = ref(0)
  const totalSteps = ref(5)
  const visitedSteps = ref<Set<number>>(new Set([0]))

  // ─── Form Data (reactive for deep tracking) ───
  const formData = reactive({
    // Step 1: Driver
    insuranceType: '',
    primaryDriver: false,
    driverName: '',
    driverBirthYear: '',
    additionalDrivers: [] as string[],
    customerGroup: '',
    accompaniedDriving: false,
    housingType: '',
    postalCode: '',

    // Step 2: Vehicle
    vehicleSelectionMethod: 'list' as 'list' | 'hsn',
    brand: '',
    model: '',
    engine: '',
    hsnTsn: '',
    firstRegistration: '',
    holderRegistration: '',
    accompaniedDrivingVehicle: false,
    damageClass: '',
    kaskoClass: '',
    annualMileage: 0,

    // Step 3: Tariff
    selectedTariff: '',
    tariffMileage: 0,
    tariffLevel: false,
    insuranceLevel: 0,
    accidentInsurance: [] as string[],
    workshopBinding: false,
    driverProtection: [] as string[],
    kaskoPlus: false,
    roadAssistance: [] as string[],
    paymentFrequency: 0,
    deductible: 0,
  })

  // ─── Validation State ───
  const stepErrors = ref<Record<number, string[]>>({})

  // ─── Computed Getters ───

  /** Whether we are on the first step */
  const isFirstStep = computed(() => currentStep.value === 0)

  /** Whether we are on the last step */
  const isLastStep = computed(() => currentStep.value === totalSteps.value - 1)

  /** Overall completion percentage */
  const progress = computed(() => {
    const filledFields = Object.values(formData).filter(
      (v) => v !== '' && v !== false && v !== 0,
    ).length
    const totalFields = Object.keys(formData).length
    return Math.round((filledFields / totalFields) * 100)
  })

  /** Step-by-step completion summary */
  const stepSummary = computed(() => [
    {
      label: 'Driver',
      complete: !!(formData.postalCode && formData.customerGroup),
    },
    {
      label: 'Vehicle',
      complete: !!(formData.brand && formData.model),
    },
    { label: 'Vehicle Details', complete: !!formData.damageClass },
    {
      label: 'Tariff',
      complete: !!formData.selectedTariff,
    },
    {
      label: 'Recap',
      complete: false,
    },
  ])

  /** Check if a given step has validation errors */
  const hasErrors = computed(() => (step: number) => (stepErrors.value[step]?.length ?? 0) > 0)

  // ─── Actions ───

  function nextStep() {
    if (currentStep.value < totalSteps.value - 1) {
      currentStep.value++
      visitedSteps.value.add(currentStep.value)
    }
  }

  function prevStep() {
    if (currentStep.value > 0) {
      currentStep.value--
    }
  }

  function goToStep(index: number) {
    if (index >= 0 && index < totalSteps.value) {
      currentStep.value = index
      visitedSteps.value.add(index)
    }
  }

  function setStepErrors(step: number, errors: string[]) {
    stepErrors.value[step] = errors
  }

  function clearStepErrors(step: number) {
    delete stepErrors.value[step]
  }

  /**
   * Store Composition: using another store inside this one.
   * The notification store is called lazily (inside the action)
   * to avoid circular dependency issues.
   */
  function submitForm() {
    const notifications = useNotificationStore()
    notifications.add({
      type: 'success',
      title: 'Form submitted',
      message: `Completed ${progress.value}% of fields`,
    })
  }

  /** Manual $reset equivalent for setup stores */
  function resetForm() {
    currentStep.value = 0
    visitedSteps.value = new Set([0])
    stepErrors.value = {}
    Object.assign(formData, {
      insuranceType: '',
      primaryDriver: false,
      driverName: '',
      driverBirthYear: '',
      additionalDrivers: [],
      customerGroup: '',
      accompaniedDriving: false,
      housingType: '',
      postalCode: '',
      vehicleSelectionMethod: 'list',
      brand: '',
      model: '',
      engine: '',
      hsnTsn: '',
      firstRegistration: '',
      holderRegistration: '',
      accompaniedDrivingVehicle: false,
      damageClass: '',
      kaskoClass: '',
      annualMileage: 0,
      selectedTariff: '',
      tariffMileage: 0,
      tariffLevel: false,
      insuranceLevel: 0,
      accidentInsurance: [],
      workshopBinding: false,
      driverProtection: [],
      kaskoPlus: false,
      roadAssistance: [],
      paymentFrequency: 0,
      deductible: 0,
    })
    localStorage.removeItem('form-data')
  }

  // ─── Persistence with watch() ───

  /**
   * watch() with { deep: true } observes all nested mutations inside
   * the reactive formData object and auto-saves to localStorage.
   * This is the "auto-save" pattern.
   */
  watch(
    () => ({ ...formData }),
    (data) => {
      localStorage.setItem('form-data', JSON.stringify(data))
    },
    { deep: true },
  )

  /** Load persisted data on store creation */
  function hydrate() {
    const saved = localStorage.getItem('form-data')
    if (saved) {
      try {
        Object.assign(formData, JSON.parse(saved))
        // Migrate old data: ensure array fields are arrays (not booleans from older schema)
        const arrayFields: (keyof typeof formData)[] = [
          'additionalDrivers',
          'accidentInsurance',
          'driverProtection',
          'roadAssistance',
        ]
        for (const key of arrayFields) {
          if (!Array.isArray(formData[key])) {
            ;(formData as Record<string, unknown>)[key] = []
          }
        }
      } catch {
        localStorage.removeItem('form-data')
      }
    }
  }

  /** Formatted summary for recap/PDF export (raw values for proper filtering) */
  const exportData = computed(() => ({
    driver: {
      Versicherungstyp: formData.insuranceType,
      Hauptfahrer: formData.primaryDriver,
      Name: formData.driverName,
      Geburtsjahr: formData.driverBirthYear,
      'Weitere Fahrer': [...formData.additionalDrivers],
      Kundengruppe: formData.customerGroup,
      'Begleitetes Fahren': formData.accompaniedDriving,
      Wohnsituation: formData.housingType,
      Postleitzahl: formData.postalCode,
    },
    vehicle: {
      Fahrzeugwahl: formData.vehicleSelectionMethod === 'list' ? 'Liste' : 'HSN/TSN',
      Marke: formData.brand,
      Modell: formData.model,
      Motor: formData.engine,
      'HSN/TSN': formData.hsnTsn,
      'Erstzulassung Fahrzeug': formData.firstRegistration,
      'Erstzulassung Halter': formData.holderRegistration,
      'Begleitetes Fahren (Fahrzeug)': formData.accompaniedDrivingVehicle,
      Schadenfreiheitsklasse: formData.damageClass,
      'Kasko-Klasse': formData.kaskoClass,
      Jahresfahrleistung: formData.annualMileage,
    },
    tariff: {
      Tarif: formData.selectedTariff,
      'Fahrleistung (Tarif)': formData.tariffMileage,
      Tariftyp: formData.tariffLevel,
      'KFZ-Versicherung': formData.insuranceLevel,
      'KFZ-Unfallversicherung': [...formData.accidentInsurance],
      Werkstattbindung: formData.workshopBinding,
      Fahrerschutz: [...formData.driverProtection],
      'Kasko Plus': formData.kaskoPlus,
      Autoschutzbrief: [...formData.roadAssistance],
      Bezahlung: formData.paymentFrequency,
      Selbstbeteiligung: formData.deductible,
    },
  }))

  hydrate()

  return {
    // State
    currentStep,
    totalSteps,
    visitedSteps,
    formData,
    stepErrors,
    // Getters
    isFirstStep,
    isLastStep,
    progress,
    stepSummary,
    hasErrors,
    exportData,
    // Actions
    nextStep,
    prevStep,
    goToStep,
    setStepErrors,
    clearStepErrors,
    submitForm,
    resetForm,
  }
})
