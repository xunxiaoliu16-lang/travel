<template>
    <div class="content" style="background-color:rgb(246 246 246)">
        <v-head></v-head>
        <router-view style="background-color: rgb(246 246 246)"  :key="$route.fullPath"></router-view>
        <v-footer></v-footer>
    </div>
</template>

<script>
    import vHead from './Header.vue';
    import vFooter from './Footer.vue';

    export default {
        components: {
            vHead,
            vFooter
        }
    };
</script>
