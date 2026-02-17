<script setup lang="ts">
/**
 * Component: StepperWizard
 *
 * Vue.js Concepts Demonstrated:
 * ─────────────────────────────
 * - KeepAlive: Caches step components so form data is preserved
 *   when navigating between steps (no re-mount, no data loss).
 * - Named Slots: Each step uses a named slot (step-1, step-2, etc.)
 *   allowing the parent to inject arbitrary content.
 * - Transition (mode="out-in"): Smooth slide animation between steps
 *   with directional awareness (forward vs backward).
 * - Pinia store: Step state is managed centrally, not locally.
 * - computed(): Derived visible headers filtering hidden steps.
 */
import { computed, ref } from 'vue'
import { useDevice } from '@/composables/useDevice'
import { useFormStore } from '@/stores/form'
import type { StepperOptions } from '@/types/form'

const props = defineProps<{
  options: StepperOptions
  header: string
  money: string
}>()

const { isDesktop } = useDevice()
const formStore = useFormStore()
const transitionName = ref('stepper-forward')

const visibleHeaders = computed(() => props.options.headers.filter((h) => h.title !== 'hidden'))

function getStepNumber(index: number): number {
  return index >= 2 ? index : index + 1
}

function getRealIndex(visibleIndex: number): number {
  let count = -1
  for (let i = 0; i < props.options.headers.length; i++) {
    if (props.options.headers[i].title !== 'hidden') count++
    if (count === visibleIndex) return i
  }
  return visibleIndex
}

function navigate(direction: 'next' | 'prev') {
  transitionName.value = direction === 'next' ? 'stepper-forward' : 'stepper-backward'
  if (direction === 'next') {
    formStore.nextStep()
  } else {
    formStore.prevStep()
  }
}

function slideTo(realIndex: number) {
  if (formStore.currentStep === realIndex) return
  transitionName.value = formStore.currentStep > realIndex ? 'stepper-backward' : 'stepper-forward'
  formStore.goToStep(realIndex)
}
</script>

<template>
  <div class="stepper">
    <div class="stepper__top" :class="{ 'stepper__top--mobile': !isDesktop }">
      <h5 class="stepper__header">{{ header }}</h5>

      <div v-if="isDesktop" class="stepper__indicators">
        <div
          v-for="(item, vIndex) in visibleHeaders"
          :key="vIndex"
          :class="[
            'stepper__step',
            {
              'stepper__step--active': getRealIndex(vIndex) <= formStore.currentStep,
              'stepper__step--current': getRealIndex(vIndex) === formStore.currentStep,
            },
          ]"
        >
          <div class="stepper__indicator">
            <div v-if="vIndex > 0" class="stepper__line" />
            <div class="stepper__circle" @click="slideTo(getRealIndex(vIndex))">
              {{ getStepNumber(vIndex) }}
            </div>
          </div>
          <div class="stepper__title">{{ item.title }}</div>
        </div>
      </div>

      <h5 class="stepper__money">{{ money }}</h5>
    </div>

    <div v-if="!isDesktop" class="stepper__indicators stepper__indicators--mobile">
      <div
        v-for="(item, vIndex) in visibleHeaders"
        :key="vIndex"
        :class="[
          'stepper__step',
          {
            'stepper__step--active': getRealIndex(vIndex) <= formStore.currentStep,
            'stepper__step--current': getRealIndex(vIndex) === formStore.currentStep,
          },
        ]"
      >
        <div class="stepper__indicator">
          <div v-if="vIndex > 0" class="stepper__line" />
          <div class="stepper__circle" @click="slideTo(getRealIndex(vIndex))">
            {{ getStepNumber(vIndex) }}
          </div>
        </div>
        <div class="stepper__title">{{ item.title }}</div>
      </div>
    </div>

    <!-- KeepAlive caches component instances so form state is preserved -->
    <div class="stepper__body">
      <Transition :name="transitionName" mode="out-in">
        <KeepAlive>
          <div :key="formStore.currentStep" class="stepper__content">
            <slot :name="`step-${formStore.currentStep + 1}`" />
          </div>
        </KeepAlive>
      </Transition>
    </div>

    <div class="stepper__footer">
      <button
        v-if="!formStore.isFirstStep"
        class="stepper__btn stepper__btn--prev"
        @click="navigate('prev')"
      >
        {{ options.prevText || 'Prev' }}
      </button>
      <button
        v-if="!formStore.isLastStep"
        class="stepper__btn stepper__btn--next"
        @click="navigate('next')"
      >
        {{ options.nextText || 'Next' }}
      </button>
      <button
        v-if="formStore.isLastStep"
        class="stepper__btn stepper__btn--submit"
        @click="formStore.submitForm()"
      >
        Submit
      </button>
    </div>
  </div>
</template>

<style scoped>
.stepper {
  padding: var(--spacing-lg);
  display: flex;
  flex-direction: column;
  align-items: center;
}

.stepper__top {
  display: grid;
  width: 100%;
  grid-template-columns: 1fr 2fr 1fr;
  align-items: center;
  justify-items: center;
  text-align: center;
}

.stepper__top--mobile {
  display: flex;
  justify-content: space-between;
}

.stepper__header {
  font-weight: 400;
  color: var(--color-text-muted);
}

.stepper__money {
  font-weight: 700;
  color: var(--color-primary);
}

.stepper__indicators {
  display: flex;
  align-items: flex-start;
  justify-content: center;
  padding: var(--spacing-md);
}

.stepper__indicators--mobile {
  width: 100%;
}

.stepper__step {
  display: flex;
  flex-direction: column;
  align-items: center;
}

.stepper__indicator {
  display: flex;
  align-items: center;
}

.stepper__line {
  display: inline-flex;
  width: 100px;
  height: 3px;
  background: var(--color-border);
  transition: background var(--transition);
}

.stepper__circle {
  display: inline-flex;
  width: 42px;
  height: 42px;
  border-radius: var(--radius-full);
  background: var(--color-bg-alt);
  color: var(--color-text-muted);
  align-items: center;
  justify-content: center;
  cursor: pointer;
  font-weight: 700;
  border: 2px solid var(--color-border);
  transition: all var(--transition);
}

.stepper__step--active .stepper__circle,
.stepper__step--active .stepper__line {
  background: var(--color-primary);
  border-color: var(--color-primary);
  color: var(--color-text-inverse);
}

.stepper__step--current .stepper__circle {
  box-shadow: var(--shadow-glow);
  transform: scale(1.1);
}

.stepper__title {
  text-transform: capitalize;
  width: 100px;
  text-align: center;
  margin-top: var(--spacing-xs);
  font-size: var(--font-size-sm);
  color: var(--color-text-muted);
}

.stepper__step--active .stepper__title {
  color: var(--color-text);
  font-weight: 600;
}

.stepper__body {
  width: 100%;
  overflow: hidden;
  margin-top: var(--spacing-md);
}

.stepper__content {
  min-width: 100%;
}

.stepper__footer {
  display: flex;
  width: 100%;
  justify-content: flex-end;
  gap: var(--spacing-sm);
  margin-top: var(--spacing-lg);
}

.stepper__btn {
  padding: 0.625rem var(--spacing-xl);
  border: none;
  border-radius: var(--radius);
  font-size: var(--font-size-base);
  font-weight: 600;
  color: var(--color-text-inverse);
  transition: all var(--transition);
}

.stepper__btn:hover {
  transform: translateY(-1px);
  box-shadow: var(--shadow-md);
}

.stepper__btn--prev {
  background: var(--color-secondary);
}

.stepper__btn--next {
  background: var(--color-primary);
}

.stepper__btn--next:hover {
  background: var(--color-primary-hover);
}

.stepper__btn--submit {
  background: linear-gradient(135deg, var(--color-success), #059669);
}

@media screen and (max-width: 768px) {
  .stepper {
    padding: var(--spacing-sm);
  }

  .stepper__line {
    width: 60px;
  }
}

.stepper-forward-enter-active,
.stepper-forward-leave-active,
.stepper-backward-enter-active,
.stepper-backward-leave-active {
  transition:
    transform 0.3s ease,
    opacity 0.3s ease;
}

.stepper-forward-enter-from {
  transform: translateX(60px);
  opacity: 0;
}

.stepper-forward-leave-to {
  transform: translateX(-60px);
  opacity: 0;
}

.stepper-backward-enter-from {
  transform: translateX(-60px);
  opacity: 0;
}

.stepper-backward-leave-to {
  transform: translateX(60px);
  opacity: 0;
}
</style>
