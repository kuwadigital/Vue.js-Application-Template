<template>
  
    <div class="d-flex justify-content-end">
            <mdb-btn color="grey" @click="$emit('onback')">{{back}}</mdb-btn>
            <mdb-btn color="orange" @click="$emit('onnext')">{{next}}</mdb-btn>
        </div>

</template>

<script>

import {mdbBtn} from 'mdbvue';


export default {
    name : "FormButtons",
    components : {
        mdbBtn
    },
    props : ['data','onnext','onback'],
    data() {
        return {
            back : this.data.back,
            next : this.data.next
        }
    }

}
</script>

<style>

</style>