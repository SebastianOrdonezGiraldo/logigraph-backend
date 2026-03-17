function PageContainer({ title, description, children }) {
  return (
    <section className="page-container">
      <header className="page-header">
        <h2>{title}</h2>
        {description ? <p>{description}</p> : null}
      </header>
      {children}
    </section>
  );
}

export default PageContainer;
