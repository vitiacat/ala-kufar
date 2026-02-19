<script setup lang="ts">
import type { Item } from "~/types/Item";
import type { City } from "~/types/City";

type PagedItems = { pages: number; items: Item[] };

const page = ref(1);
const city = ref<string | undefined>(undefined);
const search = ref<string>("");
const items = ref<PagedItems | null>(null);

const { data: cities } = await useFetch<City[]>("/api/cities");
const citiesAsItems = computed(() =>
    cities.value?.map((it) => ({ label: it.name, value: it.id.toString() })),
);

watchEffect(async () => {
    const { data } = await useFetch<PagedItems>(
        "/api/items?page=" +
            (page.value - 1) +
            "&city=" +
            (city.value ?? "") +
            "&query=" +
            search.value,
    );
    if (data.value) {
        items.value = data.value;
    }
    await nextTick(() => {
        scrollTo({ top: 0, left: 0, behavior: "smooth" });
    });
});
</script>

<template>
    <div class="flex p-8">
        <div v-if="items" class="flex flex-col items-center gap-2 w-full">
            <div class="flex w-full gap-1">
                <USelect
                    class="w-full"
                    :loading="citiesAsItems == null"
                    icon="i-lucide-building-2"
                    v-model="city"
                    :items="citiesAsItems"
                    placeholder="Город"
                />
                <UButton
                    v-if="city"
                    @click="city = undefined"
                    variant="ghost"
                    icon="i-lucide-x"
                />
            </div>
            <UInput
                class="w-full"
                icon="i-lucide-search"
                v-model="search"
                placeholder="Поиск"
                @input="page = 1"
            />
            <div class="grid grid-cols-1 md:grid-cols-3 gap-4">
                <ItemCard
                    v-for="item in items.items"
                    :item="item"
                    :key="item.id"
                />
            </div>
            <div v-if="items.items.length == 0">Ничего не найдено</div>
            <UPagination v-else v-model:page="page" :total="items.pages * 10" />
        </div>
        <div v-else class="text-center">Загрузка</div>
    </div>
</template>
