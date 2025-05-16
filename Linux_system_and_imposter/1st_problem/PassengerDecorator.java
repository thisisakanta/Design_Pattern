public abstract class PassengerDecorator implements Passenger{

    protected Passenger decoratedPassenger;
    public  PassengerDecorator(Passenger decoratedPassenger)
    {
        this.decoratedPassenger=decoratedPassenger;
    }
    @Override
    public void repair() {
        decoratedPassenger.repair();
    }

    @Override
    public void work() {
        decoratedPassenger.work();
    }

    @Override
    public void login() {
            decoratedPassenger.login();
    }

    @Override
    public void logout() {
        decoratedPassenger.logout();
    }
}
