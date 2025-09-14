<template>
  <div>
    <div v-if="loading">Loading...</div>
    <div v-else>
      <table>
        <thead>
          <tr>
            <th>Name</th>
            <th>Address</th>
            <th>Email</th>
            <th>Telephone</th>
            <th>ID</th>
          </tr>
        </thead>
        <tbody>
          <tr v-for="user in users" :key="user.id">
            <td>{{ user.name }}</td>
            <td>{{ user.address }}</td>
            <td>{{ user.email }}</td>
            <td>{{ user.telephone }}</td>
            <td>{{ user.id }}</td>
          </tr>
        </tbody>
      </table>
      <div class="pagination">
        <button :disabled="page === 1" @click="changePage(page - 1)">Previous</button>
        <span>Page {{ page }} of {{ totalPages }}</span>
        <button :disabled="page === totalPages" @click="changePage(page + 1)">Next</button>
      </div>
    </div>
  </div>
</template>

<script>
import axios from 'axios';

export default {
  data() {
    return {
      users: [],
      page: 1,
      size: 10,
      totalPages: 0,
      loading: false,
    };
  },
  methods: {
    async fetchUsers() {
      this.loading = true;
      try {
        const response = await axios.get(`http://localhost:8080/v1/digg/user`, {
          params: { page: this.page, size: this.size },
        });
        const data = response.data;
        this.users = data.content;
        this.totalPages = Math.ceil(data.totalElements / this.size);
      } catch (error) {
        console.error('Error fetching users:', error);
      } finally {
        this.loading = false;
      }
    },
    changePage(newPage) {
      this.page = newPage;
      this.fetchUsers();
    },
  },
  mounted() {
    this.fetchUsers();
  },
};
</script>

<style>
.pagination {
  margin-top: 10px;
}
.pagination button {
  margin: 0 5px;
}
</style>
