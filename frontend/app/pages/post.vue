<script setup lang="ts">
import * as v from "valibot";
import type { FormSubmitEvent } from "@nuxt/ui";
import type { Item } from "~/types/Item";
import type { City } from "~/types/City";

const schema = v.object({
    title: v.pipe(
        v.string(),
        v.minLength(8, "Минимум 8 символов"),
        v.maxLength(32, "Максимум 32 символа"),
    ),
    description: v.pipe(
        v.string(),
        v.minLength(8, "Минимум 8 символов"),
        v.maxLength(256, "Максимум 256 символов"),
    ),
    cityId: v.string("Выберите город"),
    price: v.number("Введите цену"),
});

type Schema = v.InferOutput<typeof schema>;

const state = reactive({
    title: "",
    description: "",
    cityId: undefined,
    price: 0.0,
});

const { data: cities } = await useFetch<City[]>("/api/cities");
const citiesAsItems = computed(() =>
    cities.value?.map((it) => ({ label: it.name, value: it.id.toString() })),
);

const toast = useToast();

async function onSubmit(event: FormSubmitEvent<Schema>) {
    try {
        const data = await $fetch<Item>("/api/items", {
            method: "PUT",
            body: event.data,
        });

        toast.add({ description: "Объявление создано", color: "success" });
        navigateTo("/items/" + data.id);
    } catch (e: unknown) {
        if (e instanceof Error && e.name == "FetchError") {
            toast.add({
                title: "Ошибка",
                description: (e as any).data.message,
                color: "error",
            });
        }
    }
}
</script>

<template>
    <div
        class="flex h-[calc(100vh-var(--ui-header-height))] justify-center items-center"
    >
        <UPageCard class="w-[80%] lg:w-1/3" title="Создать объявление">
            <UForm
                :schema="schema"
                :state="state"
                class="space-y-4"
                @submit="onSubmit"
            >
                <UFormField label="Заголовок" name="title">
                    <UInput class="w-full" v-model="state.title" />
                </UFormField>

                <UFormField label="Описание" name="description">
                    <UTextarea class="w-full" v-model="state.description" />
                </UFormField>

                <UFormField label="Город" name="cityId">
                    <USelect
                        class="w-full"
                        :loading="citiesAsItems == null"
                        v-model="state.cityId"
                        :items="citiesAsItems"
                        placeholder="Город"
                    />
                </UFormField>

                <UFormField label="Цена" name="price">
                    <UInputNumber
                        class="w-full"
                        v-model="state.price"
                        :min="0.0"
                        :max="9999999.0"
                        :step-snapping="false"
                        :format-options="{
                            style: 'currency',
                            currency: 'BYN',
                            currencyDisplay: 'code',
                            currencySign: 'standard',
                        }"
                    />
                </UFormField>

                <UButton class="w-full justify-center" type="submit">
                    Создать
                </UButton>
            </UForm>
        </UPageCard>
    </div>
</template>
