<script setup lang="ts">
import type { User } from "~/types/User";
import type { Item } from "~/types/Item";

const route = useRoute();

const { data: profile, pending } = await useFetch<User & { items: Item[] }>(
    "/api/users/" + route.params.id,
);
</script>

<template>
    <div class="flex p-8 justify-center">
        <div v-if="pending">Загрузка</div>
        <div v-else-if="profile" class="flex items-center flex-col gap-6">
            <h2 class="text-xl">Пользователь {{ profile.name }}</h2>
            <div
                class="grid grid-cols-1 md:grid-cols-3 gap-4"
                v-if="profile.items.length > 0"
            >
                <ItemCard
                    v-for="item in profile.items"
                    :item="item"
                    :key="item.id"
                />
            </div>
            <div v-else>Не имеет объявлений</div>
        </div>
        <div v-else>Пользователь не найден</div>
    </div>
</template>
