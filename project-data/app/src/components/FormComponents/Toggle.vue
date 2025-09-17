<template>
  <div class="form-group">
        <div class="d-flex flex-row"
            :class="tooltipAlignment === 'end' ? 'justify-content-between' : ''"
        >
            <label :class="!simple ? 'font-weight-bold' : ''">{{header}}</label>
            
            <mdb-tooltip v-if="tooltip" trigger="hover" :options="{placement: 'right'}"
                :class="tooltipAlignment === 'mid' ? 'pl-5' : ''"
            >
                <span slot="tip">{{tooltip}}</span>
                <font-awesome-icon slot="reference" :icon="icon" />
            </mdb-tooltip>
        </div>
    <div class="d-flex flex-row">
        <span class="pr-2">{{left}}</span>
        <div class="custom-control custom-switch">
            <input type="checkbox" class="custom-control-input" :id="header">
            <label class="custom-control-label" :for="header">{{right}}</label>
        </div>
    </div>
  </div>
</template>

<script>
import {  mdbTooltip } from 'mdbvue';
import { FontAwesomeIcon } from '@fortawesome/vue-fontawesome'
import { faInfoCircle } from '@fortawesome/free-solid-svg-icons'


export default {
    name: "Toggle",
    components:{
        mdbTooltip,
        FontAwesomeIcon,
    },
    props : ['data'],
    data(){
        return {
            header : this.data.label,
            left: this.data.left,
            right: this.data.right,
            tooltip: this.data.tooltip || null,
            icon: faInfoCircle,
            simple: this.data.simple || false,
            tooltipAlignment: this.data.tooltipAlignment || "end"
        }
    }
}
</script>

<style>

</style>