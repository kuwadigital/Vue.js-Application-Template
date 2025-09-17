<template>
  <div v-if="isDesktop" class="social__icons__container">
    <div  class="social__icons" v-for="(icon, index) in icons" :key="index">
      <font-awesome-icon :icon="icon" />
    </div>
  </div>
</template>

<script>
import { deviceInfo } from '../device';
import { FontAwesomeIcon } from "@fortawesome/vue-fontawesome";
import {
  faPhone,
  faEnvelope,
  faCarCrash,
  faCompass,
} from "@fortawesome/free-solid-svg-icons";

export default {
    name: "SocialIcons",
    components: {
      FontAwesomeIcon
    },
    data() {
        return {
            icons : [faPhone, faEnvelope, faCarCrash, faCompass],
            isDesktop: deviceInfo.isDesktop
        }
    }
}

</script>

<style scoped>
  .social__icons__container {
    display: flex;
    flex-direction: column;
    position: fixed;
    top: 40vh;
    right: 0;
  }

  .social__icons {
    font-size: 1.5rem;
    background: #f1f1f1;
    margin: 5px 0 5px;
    padding: 7px;
    height: 40px;
    width: 40px !important;
  }
</style>