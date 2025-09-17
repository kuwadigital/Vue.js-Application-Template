<template>
  <div id="app">

      <Header/>
      <social-icons />

      <form-index v-if="schema" :schema="schema"/>
      <div v-else>Loading..</div>
     
  </div>
</template>

<script>
  import Header from './components/Header';
  import FormIndex from './components/Form/FormIndex.vue';
  import SocialIcons from './components/SocialIcons.vue';


const URL =  "/mocks/formSchema.json";


export default {
  name: 'App',
  components: {
    Header,
    FormIndex,
    SocialIcons
  },
  data() {
    return {
      schema : null
    }
  },
  created(){

  
     fetch(URL).then(resp=> {
      resp.json().then(data=>{
          this.schema = data
      })
    } )
  },
  

}
</script>

<style>
#app {
  font-family: Avenir, Helvetica, Arial, sans-serif;
  -webkit-font-smoothing: antialiased;
  -moz-osx-font-smoothing: grayscale;
  color: #2c3e50;
}
</style>
