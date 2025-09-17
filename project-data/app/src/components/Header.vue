<template>
  <div :class="!isMobile ? 'px-3' : ''" class="d-flex justify-content-between align-items-center">
        <div class="d-flex align-items-center">
          <img
            alt="logo"
            style="width: 100px; height: 100px;"
            :style="isMobile ? 'width: 70px;' : ''"
            src="https://via.placeholder.com/100x100/007bff/ffffff?text=YOUR-LOGO"
          />
          <div
            class="d-flex ml-2 pl-2 align-items-center"
            style="border-left: 2px solid #e1e1e1; height: 60px;"
            v-if="isMobile"
          >
            <div>
              <label>YOUR COMPANY NAME</label>
              <span>Your Company Description </span>
              <span>Your Slogan Here.</span>
            </div>
          </div>
        </div>
        <div
          class="d-flex justify-content-around align-items-center"
          style="font-size: 2rem; width: 100px;"
        >
          <font-awesome-icon class="m-1" :icon="icons[0]" />
          <font-awesome-icon class="m-1" :icon="icons[isMobile ? 1 : 2]" />
          <font-awesome-icon class="m-1" v-if="isMobile" :icon="icons[2]" />
        </div>
      </div>
</template>

<script>
import { FontAwesomeIcon } from "@fortawesome/vue-fontawesome";
import {deviceInfo} from '../device';
import {
  faSearch, faBars, faUser
} from "@fortawesome/free-solid-svg-icons";

  export default {
    components: {
      FontAwesomeIcon
    },
    data () {
      return {
        icons: [faSearch, faBars, faUser],
        isMobile: deviceInfo.isMobile
      }
    }
  }
</script>

<style>

</style>