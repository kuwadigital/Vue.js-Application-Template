<template>
  
    <div class="form-group custom-control custom-checkbox">
        <div class="d-flex flex-row justify-content-between">
            <label class="font-weight-bold" style="margin-left: -1.5rem" v-if="header">{{header}}</label>

            <mdb-tooltip v-if="tooltip" trigger="hover" :options="{placement: 'right'}">
                <span slot="tip">{{tooltip}}</span>
                <font-awesome-icon slot="reference" :icon="icon" />
            </mdb-tooltip>
        </div>
        <div class="" v-for="label in labels" :key="label">
            <input type="checkbox" class="custom-control-input" :id="label">
            <label class="custom-control-label" :for="label">{{label}}</label>
        </div>

    </div>

</template>

<script>

import {  mdbTooltip } from 'mdbvue';
import { FontAwesomeIcon } from '@fortawesome/vue-fontawesome'
import { faInfoCircle } from '@fortawesome/free-solid-svg-icons'


export default {
    name: "CheckBox",
    props : ['data'],
    components:{
        mdbTooltip,
        FontAwesomeIcon,
    },
    data() {
        return {
            header: this.data.header,
            labels: this.data.labels || [this.data.label],
            tooltip: this.data.tooltip || null,
            icon: faInfoCircle
        }
    }
}
</script>

<style>

</style>