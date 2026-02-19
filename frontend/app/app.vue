<script setup lang="ts">
import type { User } from "~/types/User";

useHead({
    meta: [
        { name: "viewport", content: "width=device-width, initial-scale=1" },
    ],
    link: [{ rel: "icon", href: "/favicon.ico" }],
    htmlAttrs: {
        lang: "ru",
    },
});

const title = "Аля-Куфар";

useSeoMeta({
    title,
});

const { data: user } = await useFetch<User>("/api/users/me", {
    key: "users-me",
});
</script>

<template>
    <UApp>
        <UHeader :toggle="false">
            <template #left>
                <ULink to="/" :active="false">Аля-Куфар</ULink>
            </template>

            <template #right>
                <UColorModeButton />

                <UButton
                    v-if="!user"
                    to="/login"
                    icon="i-lucide-user"
                    color="neutral"
                    variant="ghost"
                />
                <div v-else>
                    <UButton
                        to="/post"
                        icon="i-lucide-pencil"
                        color="neutral"
                        variant="ghost"
                    />
                    <UButton
                        :to="'/profile/' + user.id"
                        icon="i-lucide-user"
                        color="neutral"
                        variant="ghost"
                    >
                        {{ user.name }}
                    </UButton>
                </div>
            </template>
        </UHeader>

        <UMain>
            <NuxtPage />
        </UMain>
    </UApp>
</template>
