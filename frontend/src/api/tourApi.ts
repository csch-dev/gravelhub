import type { Tour } from '../types/Tour'

export async function getTours(signal?: AbortSignal): Promise<Tour[]> {

    const response = await fetch('/api/tours', { signal })

    if (!response.ok) {
        throw new Error(`Could not load tours: ${response.status}`)
    }

    return response.json()
}