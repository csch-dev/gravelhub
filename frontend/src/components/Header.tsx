type HeaderProps = {
    title: string;
    subtitle: string;
}

function Header({ title, subtitle }: HeaderProps) {
    return (
        <header className="dashboard-header">
            <div>
                <h1>{title}</h1>
                <p>{subtitle}</p>
            </div>
            <button className="button" aria-label="+ Neue Tour  ">
                    + Neue Tour
            </button>
        </header>
    );
}

export default Header;