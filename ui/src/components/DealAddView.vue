<script setup>
import axios from 'axios'
import { ref, reactive, onMounted, watch } from 'vue'
import { forceLogoutOnExpiredSession } from '@/utils/session'
const formFields = ref([])
const formData = reactive({
    'currency': '', 'exchange_code': '','offer_rate': '', 'asked_rate': ''
})
const currency =ref([])
const ex_hist = ref([])
const getUi = async () => {
    try{
        const resp = await axios.get('/api/deal/addUi')
        if(resp.data.err == 2){
            await forceLogoutOnExpiredSession(resp.data.msg)
            return 
        }
        if(resp.data.err == 1){
            alert(resp.data.msg)
            return
        }
        currency.value = resp.data.data.currency
        ex_hist.value = resp.data.data.exchangeHouse
    }catch(error){
        alert("Error submitting form: " + error.message)
    }
}
onMounted(getUi)

const submitForm = async (event) => {
    const fd = new FormData()
    Object.entries(formData).forEach(([key, value]) => {
        fd.append(key, value ?? '')
    })
    try{
        const resp = await axios.post('/api/deal/add', fd)
        if(resp.data.err == 1){
            alert(resp.data.msg);
            return false;
        }
        alert(resp.data.msg);
        event.target.reset();
    }catch(error){
        alert("Error submitting form: " + error.message)
    }
}



</script>
<template>
<div id="page-wrapper" class="container-fluid">
    <div class="row">
        <div class="col-md-12">
            <h4 class="page-header text-center " id="">Add Deal Information</h4>
        </div>  
    </div>
    <div class="row">
        <div class="col-md-12">
            <div class="card">
                <div class="card-header">Add Deal Information</div>
                <div class="card-body">
                    <form @submit.prevent="submitForm">
                        <div class="row">
                            <div class="col-md-4 mb-3">
                                <label for="exchange_house" class="fw-bold">Exchange House</label>
                            </div>
                            <div class="col-md-8 mb-3">
                                <select v-model="formData.exchange_code" id="exchange_code" class="form-select" required>
                                    <option value="">Choose One</option>
                                    <option v-for="ex in ex_hist" :key="ex.exchangeCode" :value="ex.exchangeCode">{{ ex.exchangeName }}</option>
                                </select>
                            </div>
                        </div>
                        <div class="row">
                            <div class="col-md-4 mb-3">
                                <label for="currency" class="fw-bold">Dealing Foreign Currency</label>
                            </div>
                            <div class="col-md-8 mb-3">
                                <select v-model="formData.currency" id="currency" class="form-select" required>
                                    <option value="">Choose One</option>
                                    <option v-for="cur in currency" :key="cur.code" :value="cur.code">{{ cur.name }}</option>
                                </select>
                            </div>
                        </div>
                        
                        <div class="row">
                            <div class="col-md-4 mb-3">
                                <label for="offer_rate" class="fw-bold">Dealing Offiecr Offer Rate</label>
                            </div>
                            <div class="col-md-8 mb-3">
                                <input v-model="formData.offer_rate" id="offer_rate" type="text" class="form-control" required>
                            </div>
                        </div>
                        <div class="row">
                            <div class="col-md-4 mb-3">
                                <label for="offer_rate" class="fw-bold">Exchange House Asked Rate</label>
                            </div>
                            <div class="col-md-8 mb-3">
                                <input v-model="formData.asked_rate" id="asked_rate" type="text" class="form-control" required>
                            </div>
                        </div>
                        <div class="row">
                            <div class="col text-center mb-3">
                                <input type="submit" id="submit" class="btn btn-primary" name="submit" value="Submit">
                            </div>
                        </div>
                    </form>
                </div>
            </div>
        </div>
    </div>
</div>
</template>