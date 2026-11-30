package moutawakil.latifa.customerservice.coreapi.commands;

import org.axonframework.modelling.command.TargetAggregateIdentifier;

public record DeleteCustomerCommand(@TargetAggregateIdentifier String id) {
}
