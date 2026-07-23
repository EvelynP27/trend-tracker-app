import axios from "axios";

/*
 * Provides functions for communicating with
 * the Trend Tracker backend API.
 */
const API = `${import.meta.env.VITE_API_URL}/api/trends`;

export function getTrends() {
    return axios.get(API);
}

export function getTimeline(keyword) {
    return axios.get(
        `${API}/${keyword}/timeline`
    );
}

export function getSignal(keyword) {
    return axios.get(
        `${API}/${keyword}/signal`
    );
}