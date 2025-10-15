<template>
  <div style="width: 600px; margin: 40px auto;">
    <h2 style="margin-bottom:20px;">个人中心</h2>
    <el-card>
      <el-form label-width="100px" :model="form">
        <el-form-item label="UID">
          <el-input v-model="form.uid" disabled></el-input>
        </el-form-item>
        <el-form-item label="用户名">
          <el-input v-model="form.username" disabled></el-input>
        </el-form-item>
        <el-form-item label="昵称">
          <el-input v-model="form.nickName"></el-input>
        </el-form-item>
        <el-form-item>
          <el-button type="primary" @click="saveNick">保存昵称</el-button>
        </el-form-item>
      </el-form>
    </el-card>

    <el-card style="margin-top:20px;">
      <template #header>修改密码</template>
      <el-form label-width="100px" :model="pwd">
        <el-form-item label="原密码">
          <el-input type="password" v-model="pwd.oldPwd"></el-input>
        </el-form-item>
        <el-form-item label="新密码">
          <el-input type="password" v-model="pwd.newPwd"></el-input>
        </el-form-item>
        <el-form-item label="确认新密码">
          <el-input type="password" v-model="pwd.confirm"></el-input>
        </el-form-item>
        <el-form-item>
          <el-button type="warning" @click="savePwd">修改密码</el-button>
        </el-form-item>
      </el-form>
    </el-card>
  </div>
  
</template>

<script>
import { defineComponent } from 'vue'
export default defineComponent({
  name: 'Profile'
})
</script>

<script setup>
import { ref, onMounted } from 'vue'
import { ElMessage } from 'element-plus'
import { getUserInfo, updateProfile, changePassword } from '../../api/index'

const form = ref({ uid: '', username: '', nickName: '' })
const pwd = ref({ oldPwd: '', newPwd: '', confirm: '' })

const load = async () => {
  const data = await getUserInfo()
  form.value.uid = data.loginUser.uid
  form.value.username = data.loginUser.username
  form.value.nickName = data.loginUser.nickName
}

const saveNick = async () => {
  await updateProfile({ nickName: form.value.nickName })
  ElMessage.success('昵称已更新')
}

const savePwd = async () => {
  if (pwd.value.newPwd !== pwd.value.confirm) return ElMessage.error('两次输入的新密码不一致')
  await changePassword({ oldPwd: pwd.value.oldPwd, newPwd: pwd.value.newPwd })
  ElMessage.success('密码修改成功，请重新登录')
}

onMounted(load)
</script>

<style scoped>
</style>


