<script setup lang="ts">
import type { Item } from "~/types/Item";

defineProps<{ item: Item }>();
</script>

<template>
    <UPageCard variant="soft" :title="item.title" :to="'/items/' + item.id">
        <template #header>
            <img src="~/assets/background.png" class="aspect-video w-full" />
        </template>
        <template #description>
            <p>
                {{ item.description }}
            </p>
            <p class="text-lg font-bold" v-if="item.price > 0">
                {{ item.price }} руб., г. {{ item.city.name }}
            </p>
            <p class="text-lg font-bold" v-else>
                Бесплатно, г. {{ item.city.name }}
            </p>
        </template>
        <template #footer v-if="item.author">
            <UUser :name="item.author.name" :avatar="{}" />
        </template>
    </UPageCard>
</template>
