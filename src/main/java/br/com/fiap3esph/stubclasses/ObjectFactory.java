
package br.com.fiap3esph.stubclasses;

import javax.xml.namespace.QName;
import jakarta.xml.bind.JAXBElement;
import jakarta.xml.bind.annotation.XmlElementDecl;
import jakarta.xml.bind.annotation.XmlRegistry;


/**
 * This object contains factory methods for each 
 * Java content interface and Java element interface 
 * generated in the br.com.fiap3esph.stubclasses package. 
 * <p>An ObjectFactory allows you to programmatically 
 * construct new instances of the Java representation 
 * for XML content. The Java representation of XML 
 * content can consist of schema derived interfaces 
 * and classes representing the binding of schema 
 * type definitions, element declarations and model 
 * groups.  Factory methods for each of these are 
 * provided in this class.
 * 
 */
@XmlRegistry
public class ObjectFactory {

    private static final QName _Calculate_QNAME = new QName("http://service.fiap3esph.com.br/", "calculate");
    private static final QName _CalculateResponse_QNAME = new QName("http://service.fiap3esph.com.br/", "calculateResponse");
    private static final QName _ShowResult_QNAME = new QName("http://service.fiap3esph.com.br/", "showResult");
    private static final QName _ShowResultResponse_QNAME = new QName("http://service.fiap3esph.com.br/", "showResultResponse");
    private static final QName _Showname_QNAME = new QName("http://service.fiap3esph.com.br/", "showname");
    private static final QName _ShownameResponse_QNAME = new QName("http://service.fiap3esph.com.br/", "shownameResponse");
    private static final QName _Showoperator_QNAME = new QName("http://service.fiap3esph.com.br/", "showoperator");
    private static final QName _ShowoperatorResponse_QNAME = new QName("http://service.fiap3esph.com.br/", "showoperatorResponse");

    /**
     * Create a new ObjectFactory that can be used to create new instances of schema derived classes for package: br.com.fiap3esph.stubclasses
     * 
     */
    public ObjectFactory() {
    }

    /**
     * Create an instance of {@link Calculate }
     * 
     * @return
     *     the new instance of {@link Calculate }
     */
    public Calculate createCalculate() {
        return new Calculate();
    }

    /**
     * Create an instance of {@link CalculateResponse }
     * 
     * @return
     *     the new instance of {@link CalculateResponse }
     */
    public CalculateResponse createCalculateResponse() {
        return new CalculateResponse();
    }

    /**
     * Create an instance of {@link ShowResult }
     * 
     * @return
     *     the new instance of {@link ShowResult }
     */
    public ShowResult createShowResult() {
        return new ShowResult();
    }

    /**
     * Create an instance of {@link ShowResultResponse }
     * 
     * @return
     *     the new instance of {@link ShowResultResponse }
     */
    public ShowResultResponse createShowResultResponse() {
        return new ShowResultResponse();
    }

    /**
     * Create an instance of {@link Showname }
     * 
     * @return
     *     the new instance of {@link Showname }
     */
    public Showname createShowname() {
        return new Showname();
    }

    /**
     * Create an instance of {@link ShownameResponse }
     * 
     * @return
     *     the new instance of {@link ShownameResponse }
     */
    public ShownameResponse createShownameResponse() {
        return new ShownameResponse();
    }

    /**
     * Create an instance of {@link Showoperator }
     * 
     * @return
     *     the new instance of {@link Showoperator }
     */
    public Showoperator createShowoperator() {
        return new Showoperator();
    }

    /**
     * Create an instance of {@link ShowoperatorResponse }
     * 
     * @return
     *     the new instance of {@link ShowoperatorResponse }
     */
    public ShowoperatorResponse createShowoperatorResponse() {
        return new ShowoperatorResponse();
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link Calculate }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link Calculate }{@code >}
     */
    @XmlElementDecl(namespace = "http://service.fiap3esph.com.br/", name = "calculate")
    public JAXBElement<Calculate> createCalculate(Calculate value) {
        return new JAXBElement<>(_Calculate_QNAME, Calculate.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link CalculateResponse }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link CalculateResponse }{@code >}
     */
    @XmlElementDecl(namespace = "http://service.fiap3esph.com.br/", name = "calculateResponse")
    public JAXBElement<CalculateResponse> createCalculateResponse(CalculateResponse value) {
        return new JAXBElement<>(_CalculateResponse_QNAME, CalculateResponse.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link ShowResult }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link ShowResult }{@code >}
     */
    @XmlElementDecl(namespace = "http://service.fiap3esph.com.br/", name = "showResult")
    public JAXBElement<ShowResult> createShowResult(ShowResult value) {
        return new JAXBElement<>(_ShowResult_QNAME, ShowResult.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link ShowResultResponse }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link ShowResultResponse }{@code >}
     */
    @XmlElementDecl(namespace = "http://service.fiap3esph.com.br/", name = "showResultResponse")
    public JAXBElement<ShowResultResponse> createShowResultResponse(ShowResultResponse value) {
        return new JAXBElement<>(_ShowResultResponse_QNAME, ShowResultResponse.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link Showname }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link Showname }{@code >}
     */
    @XmlElementDecl(namespace = "http://service.fiap3esph.com.br/", name = "showname")
    public JAXBElement<Showname> createShowname(Showname value) {
        return new JAXBElement<>(_Showname_QNAME, Showname.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link ShownameResponse }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link ShownameResponse }{@code >}
     */
    @XmlElementDecl(namespace = "http://service.fiap3esph.com.br/", name = "shownameResponse")
    public JAXBElement<ShownameResponse> createShownameResponse(ShownameResponse value) {
        return new JAXBElement<>(_ShownameResponse_QNAME, ShownameResponse.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link Showoperator }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link Showoperator }{@code >}
     */
    @XmlElementDecl(namespace = "http://service.fiap3esph.com.br/", name = "showoperator")
    public JAXBElement<Showoperator> createShowoperator(Showoperator value) {
        return new JAXBElement<>(_Showoperator_QNAME, Showoperator.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link ShowoperatorResponse }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link ShowoperatorResponse }{@code >}
     */
    @XmlElementDecl(namespace = "http://service.fiap3esph.com.br/", name = "showoperatorResponse")
    public JAXBElement<ShowoperatorResponse> createShowoperatorResponse(ShowoperatorResponse value) {
        return new JAXBElement<>(_ShowoperatorResponse_QNAME, ShowoperatorResponse.class, null, value);
    }

}
