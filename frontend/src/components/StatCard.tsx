type StatCardProps = {
    title: string;
    value: number;
    unit: string;
}

function StatCard({ title, value, unit }: StatCardProps) {
    return (
        <article className="stat-card">
            <h3>{title}</h3>
            <p>{value.toLocaleString("de-DE", { maximumFractionDigits: 2 })} {unit}</p>
        </article>
    );
}

export default StatCard;

