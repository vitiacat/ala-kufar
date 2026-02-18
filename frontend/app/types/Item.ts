import type { City } from "~/types/City";
import type { User } from "~/types/User";

export type Item = {
    id: string;
    title: string;
    description: string;
    price: number;
    city: City;
    createdAt: string;
    author: User | null;
};
