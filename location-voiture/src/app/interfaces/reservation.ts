import { Car } from "./car";
import { Client } from "./client";

export interface Reservation {
    id: number;
    dateDebut: string;
    dateFin: string;
    montantTotal: number;
    statut: string;
    dateCreation: string;
    client: Client;
    car: Car;
}
