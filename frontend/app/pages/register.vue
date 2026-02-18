<script setup lang="ts">
import * as v from "valibot";
import type { FormSubmitEvent } from "@nuxt/ui";
import { refreshNuxtData } from "#app";

const schema = v.object({
    name: v.pipe(
        v.string(),
        v.minLength(2, "Минимум 2 символа"),
        v.maxLength(32, "Максимум 32 символов"),
    ),
    email: v.pipe(v.string(), v.email("Некорректная эл. почта")),
    password: v.pipe(
        v.string(),
        v.minLength(8, "Минимум 8 символов"),
        v.maxLength(64, "Максимум 64 символа"),
    ),
});

type Schema = v.InferOutput<typeof schema>;

const state = reactive({
    name: "",
    email: "",
    password: "",
});

const toast = useToast();
async function onSubmit(event: FormSubmitEvent<Schema>) {
    try {
        await $fetch("/api/users/register", {
            method: "POST",
            body: event.data,
        });

        toast.add({ description: "Вы успешно вошли", color: "success" });
        await refreshNuxtData("users-me");
        navigateTo("/");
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
        <UPageCard
            class="w-[80%] lg:w-1/3"
            title="Регистрация"
            description="Зарегистрируйте аккаунт, чтобы добавлять свои объявления."
        >
            <UForm
                :schema="schema"
                :state="state"
                class="space-y-4"
                @submit="onSubmit"
            >
                <UFormField label="Имя" name="name">
                    <UInput class="w-full" v-model="state.name" />
                </UFormField>

                <UFormField label="Эл. почта" name="email">
                    <UInput class="w-full" v-model="state.email" />
                </UFormField>

                <UFormField label="Пароль" name="password">
                    <UInput
                        class="w-full"
                        v-model="state.password"
                        type="password"
                    />
                </UFormField>

                <UButton class="w-full justify-center" type="submit">
                    Зарегистрироваться
                </UButton>

                <UButton
                    class="w-full justify-center"
                    variant="ghost"
                    to="/login"
                >
                    Вход
                </UButton>
            </UForm>
        </UPageCard>
    </div>
</template>
