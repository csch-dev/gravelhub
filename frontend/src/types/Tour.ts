export interface Tour {
    id: number
    name: string
    description: string | null
    distance: number
    elevationGain: number
    duration: number | null
}