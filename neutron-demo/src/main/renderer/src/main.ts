import {createApp} from 'vue'
import './style.css'
import App from './App.vue'
import {neutron} from "./neutron/neutron.ts";

createApp(App).mount('#app')

neutron.demo.test2('a').then(({payload}) => {
    console.log(payload)
})