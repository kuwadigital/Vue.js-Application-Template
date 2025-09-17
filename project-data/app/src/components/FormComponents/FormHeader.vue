<template>
    <div class="rounded orange my-2 form__header__container">
        <h5 class="form__header__counter">{{count}}</h5>
        <h3 class="font-weight-bold text-white m-0">{{label}}</h3>
    </div>
</template>

<script>
export default {
    name: "FormHeader",
    props : ['data'],
    data(){
        return {
            count : this.data.count,
            label : this.data.label    
        }
    }
}
</script>

<style scoped>
    .form__header__container {
        margin: 0;
        display: flex;
        align-items: center;
        padding: .5rem 5rem;
    }

    .form__header__counter {
        margin: 0;
        width: 40px;
        height: 40px;
        display: flex;
        margin-right: 1rem;
        color: orange;
        font-weight: bold;
        border-radius: 50%;
        align-items: center;
        background: white;
        justify-content: center;
    }

    @media screen and (max-width: 768px) {
        .form__header__container {
            padding: .5rem;
        }
    }
</style>