<script setup lang="ts">
import { FontAwesomeIcon } from '@fortawesome/vue-fontawesome'
import { faPhone, faEnvelope, faCarCrash, faCompass } from '@fortawesome/free-solid-svg-icons'
import { useDevice } from '@/composables/useDevice'

const { isDesktop } = useDevice()

const icons = [faPhone, faEnvelope, faCarCrash, faCompass]
</script>

<template>
  <aside v-if="isDesktop" class="social-icons">
    <div v-for="(icon, index) in icons" :key="index" class="social-icons__item">
      <FontAwesomeIcon :icon="icon" />
    </div>
  </aside>
</template>

<style scoped>
.social-icons {
  display: flex;
  flex-direction: column;
  position: fixed;
  top: 40vh;
  right: 0;
  z-index: 100;
}

.social-icons__item {
  font-size: 1.5rem;
  background: var(--color-light);
  margin: 5px 0;
  padding: 7px;
  height: 40px;
  width: 40px;
  display: flex;
  align-items: center;
  justify-content: center;
  transition: background var(--transition);
  cursor: pointer;
}

.social-icons__item:hover {
  background: var(--color-border);
}
</style>
