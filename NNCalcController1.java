import components.naturalnumber.NaturalNumber;
import components.naturalnumber.NaturalNumber2;

/**
 * Controller class.
 *
 * @author Daniel Koba
 */
public final class NNCalcController1 implements NNCalcController {

    /**
     * Model object.
     */
    private final NNCalcModel model;

    /**
     * View object.
     */
    private final NNCalcView view;

    /**
     * Useful constants.
     */
    private static final NaturalNumber TWO = new NaturalNumber2(2),
            INT_LIMIT = new NaturalNumber2(Integer.MAX_VALUE);
    private static final NaturalNumber ZERO = new NaturalNumber2();

    /**
     * Updates this.view to display this.model, and to allow only operations
     * that are legal given this.model.
     *
     * @param model
     *            the model
     * @param view
     *            the view
     * @ensures [view has been updated to be consistent with model]
     */
    private static void updateViewToMatchModel(NNCalcModel model, NNCalcView view) {

        NaturalNumber input = model.bottom();
        NaturalNumber output = model.top();

        view.updateBottomDisplay(input);
        view.updateTopDisplay(output);

        // cannot divide by 0 or negative number
        if (input.compareTo(ZERO) > 0) {
            view.updateDivideAllowed(true);
        } else {
            view.updateDivideAllowed(false);
        }

        // cannot subtract if 2nd number is smaller than 1st
        if (input.compareTo(output) < 0) {
            view.updateSubtractAllowed(true);
        } else {
            view.updateSubtractAllowed(false);
        }

        // input cannot be negative
        if (input.compareTo(INT_LIMIT) < 0) {
            view.updatePowerAllowed(true);
        } else {
            view.updatePowerAllowed(false);
        }

        // cannot take the root of a number less than 2
        if (input.compareTo(TWO) >= 0 && input.compareTo(INT_LIMIT) <= 0) {
            view.updateRootAllowed(true);
        } else {
            view.updateRootAllowed(false);
        }
    }

    /**
     * Constructor.
     *
     * @param model
     *            model to connect to
     * @param view
     *            view to connect to
     */
    public NNCalcController1(NNCalcModel model, NNCalcView view) {
        this.model = model;
        this.view = view;
        updateViewToMatchModel(model, view);
    }

    @Override
    public void processClearEvent() {
        /*
         * Get alias to bottom from model
         */
        NaturalNumber bottom = this.model.bottom();
        /*
         * Update model in response to this event
         */
        bottom.clear();
        /*
         * Update view to reflect changes in model
         */
        updateViewToMatchModel(this.model, this.view);
    }

    @Override
    public void processSwapEvent() {
        /*
         * Get aliases to top and bottom from model
         */
        NaturalNumber top = this.model.top();
        NaturalNumber bottom = this.model.bottom();
        /*
         * Update model in response to this event
         */
        NaturalNumber temp = top.newInstance();
        temp.transferFrom(top);
        top.transferFrom(bottom);
        bottom.transferFrom(temp);
        /*
         * Update view to reflect changes in model
         */
        updateViewToMatchModel(this.model, this.view);
    }

    @Override
    public void processEnterEvent() {

        // create nn instances for top and bottom value
        NaturalNumber top = this.model.top();
        NaturalNumber bottom = this.model.bottom();

        // copies top value from bottom
        top.copyFrom(bottom);

        // updates the view
        updateViewToMatchModel(this.model, this.view);

    }

    @Override
    public void processAddEvent() {

        NaturalNumber top = this.model.top();
        NaturalNumber bottom = this.model.bottom();

        // adds top value to bottom value
        top.add(bottom);
        // copies bottom value from top value and sets top value as 0
        bottom.transferFrom(top);

        updateViewToMatchModel(this.model, this.view);

    }

    @Override
    public void processSubtractEvent() {

        NaturalNumber top = this.model.top();
        NaturalNumber bottom = this.model.bottom();

        // subtracts bottom value from top value
        top.subtract(bottom);
        // copies bottom value from top value and sets top value as 0
        bottom.transferFrom(top);

        updateViewToMatchModel(this.model, this.view);

    }

    @Override
    public void processMultiplyEvent() {

        NaturalNumber top = this.model.top();
        NaturalNumber bottom = this.model.bottom();

        // multiplies top value and bottom value
        top.multiply(bottom);
        // copies bottom value from top value and sets top value as 0
        bottom.transferFrom(top);

        updateViewToMatchModel(this.model, this.view);

    }

    @Override
    public void processDivideEvent() {

        NaturalNumber nnTop = this.model.top();
        NaturalNumber nnBottom = this.model.bottom();

        // remainder is top number
        NaturalNumber r = nnTop.divide(nnBottom);
        nnBottom.transferFrom(nnTop);
        nnTop.transferFrom(r);

        updateViewToMatchModel(this.model, this.view);

    }

    @Override
    public void processPowerEvent() {

        NaturalNumber nnTop = this.model.top();
        NaturalNumber nnBottom = this.model.bottom();

        // bottom number is top number to the power of bottom number
        nnTop.power(nnBottom.toInt());
        nnBottom.transferFrom(nnTop);

        updateViewToMatchModel(this.model, this.view);
    }

    @Override
    public void processRootEvent() {

        NaturalNumber nnTop = this.model.top();
        NaturalNumber nnBottom = this.model.bottom();

        // bottom number is root of top number and bottom number
        nnTop.root(nnBottom.toInt());
        nnBottom.transferFrom(nnTop);

        updateViewToMatchModel(this.model, this.view);

    }

    @Override
    public void processAddNewDigitEvent(int digit) {

        NaturalNumber bottom = this.model.bottom();
        // adds digit to the right of the existing digits
        bottom.multiplyBy10(digit);

        updateViewToMatchModel(this.model, this.view);

    }

}
