<script setup lang="ts">
import type { Item } from "~/types/Item";

const route = useRoute();

const { data: item, pending } = await useFetch<Item>(
    "/api/items/" + route.params.id,
);
</script>

<template>
    <div class="flex p-8 justify-center">
        <div v-if="pending">Загрузка</div>
        <div v-else-if="item" class="grid gap-8 md:grid-cols-[60%_20%]">
            <div class="flex flex-col gap-4">
                <img
                    src="~/assets/background.png"
                    class="aspect-video w-full"
                />
                <h3 class="text-lg font-bold">Описание</h3>
                <p class="">
                    {{ item.description }}
                </p>
            </div>
            <USeparator class="md:hidden" />
            <div>
                <h1 class="text-xl font-extrabold">{{ item.title }}</h1>
                <p class="text-lg mb-1">г. {{ item.city.name }}</p>
                <p class="text-lg" v-if="item.price > 0">
                    {{ item.price }} руб.
                </p>
                <p class="text-lg" v-else>Бесплатно</p>
                <p class="mt-4" v-if="item.author">
                    <UUser
                        :name="item.author.name"
                        :avatar="{}"
                        :to="'/profile/' + item.author.id"
                    />
                </p>
            </div>
        </div>
        <div v-else>Товар не найден</div>
    </div>
</template>
