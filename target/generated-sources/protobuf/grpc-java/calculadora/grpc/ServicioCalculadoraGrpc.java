package calculadora.grpc;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 * <pre>
 * ─────────────────────────────────────────────
 * SERVICIO gRPC
 * Un solo método RPC que acepta la solicitud y devuelve la respuesta.
 * ─────────────────────────────────────────────
 * </pre>
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.41.3)",
    comments = "Source: calculadora.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class ServicioCalculadoraGrpc {

  private ServicioCalculadoraGrpc() {}

  public static final String SERVICE_NAME = "calculadora.ServicioCalculadora";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<calculadora.grpc.SolicitudMath,
      calculadora.grpc.RespuestaMath> getCalcularMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "Calcular",
      requestType = calculadora.grpc.SolicitudMath.class,
      responseType = calculadora.grpc.RespuestaMath.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<calculadora.grpc.SolicitudMath,
      calculadora.grpc.RespuestaMath> getCalcularMethod() {
    io.grpc.MethodDescriptor<calculadora.grpc.SolicitudMath, calculadora.grpc.RespuestaMath> getCalcularMethod;
    if ((getCalcularMethod = ServicioCalculadoraGrpc.getCalcularMethod) == null) {
      synchronized (ServicioCalculadoraGrpc.class) {
        if ((getCalcularMethod = ServicioCalculadoraGrpc.getCalcularMethod) == null) {
          ServicioCalculadoraGrpc.getCalcularMethod = getCalcularMethod =
              io.grpc.MethodDescriptor.<calculadora.grpc.SolicitudMath, calculadora.grpc.RespuestaMath>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Calcular"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  calculadora.grpc.SolicitudMath.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  calculadora.grpc.RespuestaMath.getDefaultInstance()))
              .setSchemaDescriptor(new ServicioCalculadoraMethodDescriptorSupplier("Calcular"))
              .build();
        }
      }
    }
    return getCalcularMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static ServicioCalculadoraStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<ServicioCalculadoraStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<ServicioCalculadoraStub>() {
        @java.lang.Override
        public ServicioCalculadoraStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new ServicioCalculadoraStub(channel, callOptions);
        }
      };
    return ServicioCalculadoraStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static ServicioCalculadoraBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<ServicioCalculadoraBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<ServicioCalculadoraBlockingStub>() {
        @java.lang.Override
        public ServicioCalculadoraBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new ServicioCalculadoraBlockingStub(channel, callOptions);
        }
      };
    return ServicioCalculadoraBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static ServicioCalculadoraFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<ServicioCalculadoraFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<ServicioCalculadoraFutureStub>() {
        @java.lang.Override
        public ServicioCalculadoraFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new ServicioCalculadoraFutureStub(channel, callOptions);
        }
      };
    return ServicioCalculadoraFutureStub.newStub(factory, channel);
  }

  /**
   * <pre>
   * ─────────────────────────────────────────────
   * SERVICIO gRPC
   * Un solo método RPC que acepta la solicitud y devuelve la respuesta.
   * ─────────────────────────────────────────────
   * </pre>
   */
  public static abstract class ServicioCalculadoraImplBase implements io.grpc.BindableService {

    /**
     */
    public void calcular(calculadora.grpc.SolicitudMath request,
        io.grpc.stub.StreamObserver<calculadora.grpc.RespuestaMath> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCalcularMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getCalcularMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                calculadora.grpc.SolicitudMath,
                calculadora.grpc.RespuestaMath>(
                  this, METHODID_CALCULAR)))
          .build();
    }
  }

  /**
   * <pre>
   * ─────────────────────────────────────────────
   * SERVICIO gRPC
   * Un solo método RPC que acepta la solicitud y devuelve la respuesta.
   * ─────────────────────────────────────────────
   * </pre>
   */
  public static final class ServicioCalculadoraStub extends io.grpc.stub.AbstractAsyncStub<ServicioCalculadoraStub> {
    private ServicioCalculadoraStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected ServicioCalculadoraStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new ServicioCalculadoraStub(channel, callOptions);
    }

    /**
     */
    public void calcular(calculadora.grpc.SolicitudMath request,
        io.grpc.stub.StreamObserver<calculadora.grpc.RespuestaMath> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getCalcularMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   * <pre>
   * ─────────────────────────────────────────────
   * SERVICIO gRPC
   * Un solo método RPC que acepta la solicitud y devuelve la respuesta.
   * ─────────────────────────────────────────────
   * </pre>
   */
  public static final class ServicioCalculadoraBlockingStub extends io.grpc.stub.AbstractBlockingStub<ServicioCalculadoraBlockingStub> {
    private ServicioCalculadoraBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected ServicioCalculadoraBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new ServicioCalculadoraBlockingStub(channel, callOptions);
    }

    /**
     */
    public calculadora.grpc.RespuestaMath calcular(calculadora.grpc.SolicitudMath request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getCalcularMethod(), getCallOptions(), request);
    }
  }

  /**
   * <pre>
   * ─────────────────────────────────────────────
   * SERVICIO gRPC
   * Un solo método RPC que acepta la solicitud y devuelve la respuesta.
   * ─────────────────────────────────────────────
   * </pre>
   */
  public static final class ServicioCalculadoraFutureStub extends io.grpc.stub.AbstractFutureStub<ServicioCalculadoraFutureStub> {
    private ServicioCalculadoraFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected ServicioCalculadoraFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new ServicioCalculadoraFutureStub(channel, callOptions);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<calculadora.grpc.RespuestaMath> calcular(
        calculadora.grpc.SolicitudMath request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getCalcularMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_CALCULAR = 0;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final ServicioCalculadoraImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(ServicioCalculadoraImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_CALCULAR:
          serviceImpl.calcular((calculadora.grpc.SolicitudMath) request,
              (io.grpc.stub.StreamObserver<calculadora.grpc.RespuestaMath>) responseObserver);
          break;
        default:
          throw new AssertionError();
      }
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public io.grpc.stub.StreamObserver<Req> invoke(
        io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        default:
          throw new AssertionError();
      }
    }
  }

  private static abstract class ServicioCalculadoraBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    ServicioCalculadoraBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return calculadora.grpc.CalculadoraProto.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("ServicioCalculadora");
    }
  }

  private static final class ServicioCalculadoraFileDescriptorSupplier
      extends ServicioCalculadoraBaseDescriptorSupplier {
    ServicioCalculadoraFileDescriptorSupplier() {}
  }

  private static final class ServicioCalculadoraMethodDescriptorSupplier
      extends ServicioCalculadoraBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    ServicioCalculadoraMethodDescriptorSupplier(String methodName) {
      this.methodName = methodName;
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.MethodDescriptor getMethodDescriptor() {
      return getServiceDescriptor().findMethodByName(methodName);
    }
  }

  private static volatile io.grpc.ServiceDescriptor serviceDescriptor;

  public static io.grpc.ServiceDescriptor getServiceDescriptor() {
    io.grpc.ServiceDescriptor result = serviceDescriptor;
    if (result == null) {
      synchronized (ServicioCalculadoraGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new ServicioCalculadoraFileDescriptorSupplier())
              .addMethod(getCalcularMethod())
              .build();
        }
      }
    }
    return result;
  }
}
