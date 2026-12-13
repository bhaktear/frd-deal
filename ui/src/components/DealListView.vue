<script setup>
import { ref, watch, onMounted, render, onUnmounted, reactive} from 'vue'
import axios from 'axios'
import { forceLogoutOnExpiredSession } from '@/utils/session'
import { useRoute   } from 'vue-router'
import { VueDatePicker } from '@vuepic/vue-datepicker';

const route = useRoute();
const deal_date = ref('');
const rows = ref([])
const showApproveModal = ref(false)
const selectedDeal = ref(null)
const  initialFormData  = reactive({'agreed_rate': '', 'status': '1', 'id': '', 'fc_amount': ''})
const formData = reactive({ ...initialFormData })
const resetForm = () => {
    Object.assign(formData, initialFormData)
}

const openApproveModal = (deal) => {
    selectedDeal.value = deal
    formData.id = deal
    showApproveModal.value = true
}
const closeApproveModal = () => {
    showApproveModal.value = false
    selectedDeal.value = null
}

const columns = [
    {data: 'sl', title: 'SL'},
    {data: 'exchangeName', title: 'Exchange Name'},
    {data: 'currency', title: 'Currency'},
    {data: 'dealDate', title: 'Deal Date'},
    {data: 'askedRate', title: 'Asked Rate'},
    {data: 'offerRate', title: 'Offer Rate'},
    {data: 'agreedRate', title: 'Agreed Rate'},
    {data: 'fcAmount', title: 'FC Amount'},
    {data: 'bdtAmount', title: 'BDT Amount'},
    {data: 'status', title: 'Status'},
    {
        data: 'null', title: 'Action',orderable: false, searchable: false,
        render: function(data, type, row){
            if (type !== 'display') return ''
            let buttons = '<div class="btn-group">';
            if(row.isApprove == 1){
                buttons += `<button class="btn btn-sm btn-primary approve-btn" data-id="${row.id}" value="1">Approve</button>`
            }
            if(row.isDeny == 1){
                buttons += `<button class="btn btn-sm btn-danger deny-btn" data-id="${row.id}" value = "2">Deny</button>`
            }
            buttons += '</div>';
            return buttons;
        }
    },
]

const options = {
    processing: true,
    serverSide: false,
    pageLength: 10,
    searching: true,
    ordering: true,
    responsive: true
}

const handleTableClick = (event) => {
    const approveBtn = event.target.closest('.approve-btn')
    const denyBtn = event.target.closest('.deny-btn')
    if(approveBtn){
        const dealId = approveBtn.dataset.id;
        if(dealId)  openApproveModal(dealId)
    }
    if(denyBtn){
        var params = {id: denyBtn.dataset.id, status: denyBtn.value}
        if(confirm("Are You sure to Deny data ?")){
            updateStatus(params)
        }
    }
}

const updateStatus = async(params) => {
    try{
        const {data} = await axios.post("/api/deal/updateStatus", params)
        if(data.err == 2){
            await forceLogoutOnExpiredSession(data.msg)
            return false
        }
        alert(data.msg)
        if(data.err == 0){
            await load()
            return true
        }
        return false
    }catch(error){
        alert("Error Getting from server")
    }
        
}

const submitForm = async (event) => {
    var params = {'status': formData.status, 'agreedRate': formData.agreed_rate, 'id': formData.id, 'fcAmount': formData.fc_amount}
    const success = await updateStatus(params)
    if(success){
        resetForm()
        closeApproveModal()
    }
    
}

const load = async (date= '') => {
    const status = route.query.status ?? ''
    const params = {'status': status, 'date': date}
    if (status !== '' && status !== null && status !== undefined) {
        params.status = status
    }
    try{
        const { data } = await axios.get('/api/deal/getList', {
            params,withCredentials: true
        })
        if(data.err == 2){
            await forceLogoutOnExpiredSession(data.msg)
            return 
        }
        if(data.err == 1){
            alert(data.msg)
            return
        }
        rows.value = data.data || []
    }catch(error){
        alert("Error Getting from sever " + error.mesaage)
    }
}

const onDealDate = async (val) => {
    load(val)
}

onMounted(() => {
    document.addEventListener('click', handleTableClick)
})
onUnmounted(() => {
  document.removeEventListener('click', handleTableClick)
})
watch(
  () => route.query.status,
  () => {
    deal_date.value = '',
    load()
  },
  { immediate: true }
)
</script>
<template>
<div id="page-wrapper" class="container-fluid">
    <div class="row">
        <div class="col-md-12">
            <h4 class="page-header text-center " id="">Deal Information</h4>
        </div>  
    </div>
    <div class="row">
        <div class="card">
            <div class="card-header">Deal Information</div>
            <div class="card-body">
                <div class="row">
                    <div class="col-md-2 form-group mb-2">
                        <!--<input type="text" class="form-control" v-model="deal_date" id="deal_date" placeholder="Date" readonly="true">-->
                        <VueDatePicker v-model="deal_date" :time-config="{ enableTimePicker: false }" :formats="{ input: 'yyyy-MM-dd' }" 
                            model-type="yyyy-MM-dd" auto-apply placeholder="Date" @update:model-value="onDealDate"></VueDatePicker> 
                    </div>
                </div>
                
                <DataTable :data="rows" :columns="columns" :options="options" class="table table-striped table-bordered" width="100%" />
            </div>
        </div>
    </div>
    <div v-if="showApproveModal" class="modal fade show d-block" tabindex="-1" role="dialog">
        <div class="modal-dialog">
            <div class="modal-content">
                <div class="modal-header">
                    <h4 class="modal-title">Approve Deal</h4>
                </div>
                <div class="modal-body">
                    <form @submit.prevent="submitForm">
                        <div class="col-md-12">
                            <div class="row">
                                <div class="col-md-4 mb-3">
                                    <label for="agreed_rate" class="fw-bold">Agreed Rate</label>
                                </div>
                                <div class="col-md-8 mb-3">
                                    <input v-model="formData.agreed_rate" id="agreed_rate" type="text" class="form-control" required>
                                </div>
                            </div>
                            <div class="row">
                                <div class="col-md-4 mb-3">
                                    <label for="fc_amount" class="fw-bold">Foreign Currency Amount</label>
                                </div>
                                <div class="col-md-8 mb-3">
                                    <input v-model="formData.fc_amount" id="agreed_rate" type="text" class="form-control" required>
                                </div>
                            </div>
                            <div class="row">
                                <input type="hidden" v-model="formData.status" id="is_agrred">
                                <input type="hidden" v-model="formData.id" id="id" >
                            </div>
                            <div class="row">
                            <div class="col text-center mb-3">
                                <input type="submit" id="submit" class="btn btn-primary" name="submit" value="Submit">
                            </div>
                        </div>
                        </div>
                    </form>
                    
                </div>
                <div class="modal-footer">
                    <button type="button" class="btn btn-default" data-dismiss="modal" @click="closeApproveModal">Close</button>
                </div>
            </div>
        </div>
    </div>

</div>
</template>
